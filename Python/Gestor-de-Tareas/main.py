import tkinter as tk
from tkinter import ttk, messagebox, simpledialog
import sqlite3

class TodoApp:
    def __init__(self, root):
        self.root = root
        self.root.title("Sistema de Gestión de Tareas")
        self.root.geometry("650x550")
        self.root.configure(bg="#f0f0f0")
        
        # Inicializar base de datos
        self.init_database()
        
        # Crear interfaz
        self.create_widgets()
        
        # Cargar tareas al iniciar
        self.load_tasks()
    
    def init_database(self):
        """Inicializa la base de datos SQLite"""
        self.conn = sqlite3.connect('tasks.db')
        self.cursor = self.conn.cursor()
        
        # Crear tabla si no existe
        self.cursor.execute('''
            CREATE TABLE IF NOT EXISTS tasks (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titulo TEXT NOT NULL,
                estado TEXT DEFAULT 'pendiente',
                fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP
            )
        ''')
        self.conn.commit()
    
    def create_widgets(self):
        """Crea los widgets de la interfaz"""
        # Título principal
        title_label = tk.Label(
            self.root, 
            text="📋 Sistema de Gestión de Tareas", 
            font=("Arial", 16, "bold"),
            bg="#f0f0f0",
            fg="#333"
        )
        title_label.pack(pady=10)
        
        # Frame para entrada de nueva tarea
        input_frame = tk.Frame(self.root, bg="#f0f0f0")
        input_frame.pack(pady=10, padx=20, fill="x")
        
        tk.Label(
            input_frame, 
            text="Nueva Tarea:", 
            font=("Arial", 10, "bold"),
            bg="#f0f0f0"
        ).pack(anchor="w")
        
        self.task_entry = tk.Entry(
            input_frame, 
            font=("Arial", 10),
            width=50
        )
        self.task_entry.pack(pady=5, fill="x")
        
        # Botón para agregar tarea
        add_btn = tk.Button(
            input_frame,
            text="➕ Agregar Tarea",
            command=self.add_task,
            bg="#4CAF50",
            fg="white",
            font=("Arial", 10, "bold"),
            cursor="hand2"
        )
        add_btn.pack(pady=5)
        
        # Frame para lista de tareas
        list_frame = tk.Frame(self.root, bg="#f0f0f0")
        list_frame.pack(pady=10, padx=20, fill="both", expand=True)
        
        tk.Label(
            list_frame, 
            text="Lista de Tareas:", 
            font=("Arial", 12, "bold"),
            bg="#f0f0f0"
        ).pack(anchor="w")
        
        # Treeview para mostrar tareas
        columns = ("ID", "Título", "Estado", "Fecha")
        self.task_tree = ttk.Treeview(list_frame, columns=columns, show="headings", height=12)
        
        # Configurar columnas
        self.task_tree.heading("ID", text="ID")
        self.task_tree.heading("Título", text="Título")
        self.task_tree.heading("Estado", text="Estado")
        self.task_tree.heading("Fecha", text="Fecha Creación")
        
        self.task_tree.column("ID", width=50)
        self.task_tree.column("Título", width=250)
        self.task_tree.column("Estado", width=120)
        self.task_tree.column("Fecha", width=180)
        
        # Scrollbar para el treeview
        scrollbar = ttk.Scrollbar(list_frame, orient="vertical", command=self.task_tree.yview)
        self.task_tree.configure(yscrollcommand=scrollbar.set)
        
        self.task_tree.pack(side="left", fill="both", expand=True)
        scrollbar.pack(side="right", fill="y")
        
        # Frame para botones de acción
        button_frame = tk.Frame(self.root, bg="#f0f0f0")
        button_frame.pack(pady=10)
        
        toggle_btn = tk.Button(
            button_frame,
            text="🔄 Cambiar Estado",
            command=self.toggle_status,
            bg="#2196F3",
            fg="white",
            font=("Arial", 10),
            cursor="hand2"
        )
        toggle_btn.pack(side="left", padx=5)
        
        edit_btn = tk.Button(
            button_frame,
            text="✏️ Editar Nombre",
            command=self.edit_task,
            bg="#9C27B0",
            fg="white",
            font=("Arial", 10),
            cursor="hand2"
        )
        edit_btn.pack(side="left", padx=5)
        
        delete_btn = tk.Button(
            button_frame,
            text="🗑️ Eliminar Seleccionadas",
            command=self.delete_task,
            bg="#f44336",
            fg="white",
            font=("Arial", 10),
            cursor="hand2"
        )
        delete_btn.pack(side="left", padx=5)
        
        list_all_btn = tk.Button(
            button_frame,
            text="📑 Listar Todas",
            command=self.list_all_tasks,
            bg="#607D8B",
            fg="white",
            font=("Arial", 10),
            cursor="hand2"
        )
        list_all_btn.pack(side="left", padx=5)
        
        refresh_btn = tk.Button(
            button_frame,
            text="🔃 Actualizar",
            command=self.load_tasks,
            bg="#FF9800",
            fg="white",
            font=("Arial", 10),
            cursor="hand2"
        )
        refresh_btn.pack(side="left", padx=5)
        
        # Bind enter key para agregar tarea
        self.task_entry.bind('<Return>', lambda event: self.add_task())
    
    def add_task(self):
        """Agrega una nueva tarea a la base de datos"""
        titulo = self.task_entry.get().strip()
        
        if not titulo:
            messagebox.showwarning("Advertencia", "Por favor ingresa un título para la tarea")
            return
        
        try:
            self.cursor.execute(
                "INSERT INTO tasks (titulo, estado) VALUES (?, ?)",
                (titulo, 'pendiente')
            )
            self.conn.commit()
            
            self.task_entry.delete(0, tk.END)
            self.load_tasks()
            messagebox.showinfo("Éxito", "Tarea agregada correctamente")
            
        except sqlite3.Error as e:
            messagebox.showerror("Error", f"Error al agregar tarea: {e}")
    
    def load_tasks(self):
        """Carga todas las tareas desde la base de datos"""
        # Limpiar treeview
        for item in self.task_tree.get_children():
            self.task_tree.delete(item)
        
        try:
            self.cursor.execute(
                "SELECT id, titulo, estado, fecha_creacion FROM tasks ORDER BY id DESC"
            )
            tasks = self.cursor.fetchall()
            
            for task in tasks:
                fecha = task[3][:16] if task[3] else "N/A"
                estado = "✅ Completada" if task[2] == 'completada' else "⏳ Pendiente"
                self.task_tree.insert("", "end", values=(task[0], task[1], estado, fecha))
                    
        except sqlite3.Error as e:
            messagebox.showerror("Error", f"Error al cargar tareas: {e}")
    
    def toggle_status(self):
        """Alterna el estado de la tarea entre pendiente y completada"""
        selected_items = self.task_tree.selection()
        
        if not selected_items:
            messagebox.showwarning("Advertencia", "Por favor selecciona al menos una tarea")
            return
        
        for item in selected_items:
            task_id = self.task_tree.item(item)["values"][0]
            current_status = self.task_tree.item(item)["values"][2]
            
            new_status = 'pendiente' if "Completada" in current_status else 'completada'
            
            try:
                self.cursor.execute(
                    "UPDATE tasks SET estado = ? WHERE id = ?",
                    (new_status, task_id)
                )
                self.conn.commit()
            except sqlite3.Error as e:
                messagebox.showerror("Error", f"Error al actualizar tarea: {e}")
        
        self.load_tasks()
        messagebox.showinfo("Éxito", "Estado(s) actualizado(s) correctamente")
    
    def edit_task(self):
        """Edita el nombre de una tarea"""
        selected_item = self.task_tree.selection()
        
        if not selected_item:
            messagebox.showwarning("Advertencia", "Por favor selecciona una tarea")
            return
        
        task_id = self.task_tree.item(selected_item[0])["values"][0]
        current_title = self.task_tree.item(selected_item[0])["values"][1]
        
        new_title = simpledialog.askstring("Editar Tarea", "Nuevo nombre:", initialvalue=current_title)
        
        if new_title and new_title.strip():
            try:
                self.cursor.execute(
                    "UPDATE tasks SET titulo = ? WHERE id = ?",
                    (new_title.strip(), task_id)
                )
                self.conn.commit()
                self.load_tasks()
                messagebox.showinfo("Éxito", "Tarea actualizada correctamente")
            except sqlite3.Error as e:
                messagebox.showerror("Error", f"Error al actualizar tarea: {e}")
    
    def delete_task(self):
        """Elimina tareas seleccionadas de la base de datos"""
        selected_items = self.task_tree.selection()
        
        if not selected_items:
            messagebox.showwarning("Advertencia", "Por favor selecciona al menos una tarea")
            return
        
        if messagebox.askyesno("Confirmar", f"¿Estás seguro de eliminar {len(selected_items)} tarea(s)?"):
            try:
                for item in selected_items:
                    task_id = self.task_tree.item(item)["values"][0]
                    self.cursor.execute("DELETE FROM tasks WHERE id = ?", (task_id,))
                self.conn.commit()
                
                self.load_tasks()
                messagebox.showinfo("Éxito", "Tareas eliminadas correctamente")
                
            except sqlite3.Error as e:
                messagebox.showerror("Error", f"Error al eliminar tarea: {e}")
    
    def list_all_tasks(self):
        """Muestra todas las tareas en una ventana aparte"""
        try:
            self.cursor.execute("SELECT id, titulo, estado, fecha_creacion FROM tasks ORDER BY id DESC")
            tasks = self.cursor.fetchall()
            
            if not tasks:
                messagebox.showinfo("Información", "No hay tareas registradas")
                return
            
            list_window = tk.Toplevel(self.root)
            list_window.title("📑 Todas las Tareas")
            list_window.geometry("600x400")
            
            text_area = tk.Text(list_window, wrap="word", font=("Arial", 10))
            text_area.pack(fill="both", expand=True, padx=10, pady=10)
            
            for task in tasks:
                estado = "✅ Completada" if task[2] == "completada" else "⏳ Pendiente"
                fecha = task[3][:16] if task[3] else "N/A"
                text_area.insert(tk.END, f"ID: {task[0]} | {estado} | {task[1]} | {fecha}\n")
            
            text_area.config(state="disabled")
        
        except sqlite3.Error as e:
            messagebox.showerror("Error", f"Error al listar tareas: {e}")
    
    def __del__(self):
        """Cierra la conexión a la base de datos al destruir el objeto"""
        if hasattr(self, 'conn'):
            self.conn.close()

def main():
    root = tk.Tk()
    app = TodoApp(root)
    
    def on_closing():
        if hasattr(app, 'conn'):
            app.conn.close()
        root.destroy()
    
    root.protocol("WM_DELETE_WINDOW", on_closing)
    root.mainloop()

if __name__ == "__main__":
    main()
