#!/usr/bin/env python3
# Shebang: indica al sistema operativo que este script debe ejecutarse con Python 3
# Solo funciona en sistemas Unix/Linux/Mac, en Windows se ignora

# -*- coding: utf-8 -*-
# Declaración de codificación: permite usar caracteres especiales como ñ, á, é, etc.
# UTF-8 es el estándar universal para texto

"""
Sistema de Transcripción de Audio a Texto
==========================================

Este programa transcribe archivos de audio a texto utilizando el modelo
Whisper de OpenAI. Procesa archivos de audio en formatos comunes (MP3, WAV,
M4A, etc.) y genera un archivo de texto con la transcripción.

Docstring principal: proporciona documentación del módulo completo
Aparece cuando se usa help(modulo) o se consulta con herramientas de documentación

Autor: Desarrollado con asistencia de IA
Fecha: Octubre 2025
Licencia: MIT

Requisitos:
-----------
- Python 3.8 o superior
- openai-whisper
- ffmpeg (instalado en el sistema)

Instalación:
------------
pip install openai-whisper
pip install setuptools-rust  # Si hay errores de instalación

En Windows/Mac/Linux, también instalar ffmpeg:
- Windows: descargar desde https://ffmpeg.org/download.html
- Mac: brew install ffmpeg
- Linux: sudo apt-get install ffmpeg
"""

# ============================================================================
# IMPORTACIÓN DE LIBRERÍAS
# ============================================================================
# Esta sección importa todas las librerías necesarias para el funcionamiento del programa

import whisper

# Importa la librería whisper de OpenAI
# Proporciona funciones para cargar modelos y transcribir audio
# Es la librería principal del programa

import sys

# Importa el módulo sys (system) de Python
# Permite acceder a argumentos de línea de comandos (sys.argv)
# También permite terminar el programa con códigos de error (sys.exit)

import os

# Importa el módulo os (operating system)
# Proporciona funciones para trabajar con archivos y directorios
# Ejemplos: verificar si existe un archivo, dividir rutas, etc.

from datetime import datetime

# Importa solo la clase datetime del módulo datetime
# Se usa para obtener fecha y hora actual
# Ejemplo: datetime.now() retorna la fecha/hora en este momento

import warnings

# Importa el módulo warnings
# Permite controlar las advertencias que Python muestra
# Lo usamos para silenciar advertencias no importantes

# Suprimir advertencias de FutureWarning que pueden aparecer
warnings.filterwarnings("ignore", category=FutureWarning)
# filterwarnings: configura el filtro de advertencias
# "ignore": indica que ignore (no muestre) estas advertencias
# category=FutureWarning: solo ignora advertencias sobre funciones que cambiarán en el futuro
# Esto evita que aparezcan mensajes confusos durante la ejecución


# ============================================================================
# FUNCIONES PRINCIPALES
# ============================================================================
# Esta sección define todas las funciones que ejecutan la lógica del programa


def verificar_archivo(ruta_audio):
    # Definición de la función verificar_archivo
    # Recibe un parámetro: ruta_audio (string con la ubicación del archivo)
    # El objetivo es validar que el archivo existe y tiene formato válido

    """
    Verifica que el archivo de audio existe y tiene una extensión válida.

    Docstring de la función: explica qué hace, qué recibe y qué retorna
    Es buena práctica documentar todas las funciones

    Parámetros:
    -----------
    ruta_audio : str
        Ruta al archivo de audio a verificar

    Retorna:
    --------
    bool
        True si el archivo es válido, False en caso contrario

    Ejemplos:
    ---------
    >>> verificar_archivo("audio.mp3")
    True
    >>> verificar_archivo("noexiste.mp3")
    False
    """

    # Lista de extensiones de audio soportadas por Whisper
    extensiones_validas = [".mp3", ".wav", ".m4a", ".ogg", ".flac", ".webm", ".mp4"]
    # Creamos una lista con strings
    # Cada string representa una extensión de archivo de audio
    # El punto (.) al inicio es importante para comparar correctamente
    # Esta lista define qué archivos puede procesar el programa

    # Verificar si el archivo existe en el sistema de archivos
    if not os.path.exists(ruta_audio):
        # os.path.exists() verifica si una ruta existe en el disco
        # Retorna True si existe, False si no existe
        # "not" invierte el resultado: if not True = if False
        # Este bloque se ejecuta solo si el archivo NO existe

        print(f"❌ Error: El archivo '{ruta_audio}' no existe.")
        # print() muestra un mensaje en la consola
        # f"..." es un f-string: permite insertar variables dentro del texto
        # {ruta_audio} se reemplaza por el valor de la variable
        # ❌ es un emoji que hace el mensaje más visual

        return False
        # return termina la función y devuelve un valor
        # False indica que la verificación falló
        # El código después de return no se ejecuta

    # Obtener la extensión del archivo y convertirla a minúsculas
    extension = os.path.splitext(ruta_audio)[1].lower()
    # os.path.splitext() divide la ruta en (nombre, extensión)
    # Ejemplo: "audio.mp3" -> ("audio", ".mp3")
    # [1] selecciona solo la extensión (segundo elemento)
    # .lower() convierte a minúsculas: ".MP3" -> ".mp3"
    # Esto hace que la comparación sea case-insensitive

    # Verificar si la extensión está en la lista de formatos soportados
    if extension not in extensiones_validas:
        # "in" verifica si un elemento está en una lista
        # "not in" verifica si NO está en la lista
        # Este bloque se ejecuta si el formato no es soportado

        print(f"❌ Error: Formato '{extension}' no soportado.")
        # Informa al usuario qué formato intentó usar

        print(f"   Formatos válidos: {', '.join(extensiones_validas)}")
        # ', '.join(lista) une elementos de una lista con comas
        # Ejemplo: ['.mp3', '.wav'] -> ".mp3, .wav"
        # Muestra al usuario cuáles son los formatos válidos

        return False
        # Retorna False indicando que el archivo no es válido

    return True
    # Si llegamos aquí, todas las verificaciones pasaron
    # Retorna True indicando que el archivo es válido


def cargar_modelo(nombre_modelo="base"):
    # Definición de función con parámetro por defecto
    # nombre_modelo="base" significa que si no se proporciona, usará "base"
    # Ejemplo: cargar_modelo() es igual a cargar_modelo("base")

    """
    Carga el modelo de Whisper especificado.

    La primera vez que se ejecuta descarga el modelo desde internet.
    Las ejecuciones posteriores usan el modelo en caché local.

    Parámetros:
    -----------
    nombre_modelo : str, opcional
        Nombre del modelo a cargar. Opciones:
        - 'tiny': Más rápido, menos preciso (39M parámetros)
        - 'base': Balance velocidad/precisión (74M parámetros)
        - 'small': Buena precisión (244M parámetros)
        - 'medium': Alta precisión (769M parámetros)
        - 'large': Máxima precisión (1550M parámetros)
        Por defecto: 'base'

    Retorna:
    --------
    whisper.model.Whisper
        Modelo de Whisper cargado y listo para usar

    Ejemplos:
    ---------
    >>> modelo = cargar_modelo("small")
    >>> modelo = cargar_modelo()  # Usa 'base' por defecto
    """

    print(f"\n🔄 Cargando modelo '{nombre_modelo}'...")
    # \n crea una línea nueva (salto de línea)
    # Mejora la legibilidad de la salida en consola
    # Informa al usuario qué modelo se está cargando

    print("   (La primera vez descargará el modelo, puede tardar unos minutos)")
    # Mensaje informativo importante para la primera ejecución
    # Los espacios al inicio crean indentación visual
    # Advierte al usuario que puede tomar tiempo

    try:
        # Inicia un bloque try-except para manejo de errores
        # El código dentro de try se intenta ejecutar
        # Si hay un error, se captura en except

        # Cargar el modelo usando la función load_model de Whisper
        modelo = whisper.load_model(nombre_modelo)
        # whisper.load_model() es una función de la librería whisper
        # Descarga el modelo si no existe localmente
        # Carga el modelo en memoria y lo retorna
        # El modelo descargado se guarda en ~/.cache/whisper/

        print("✅ Modelo cargado exitosamente\n")
        # \n al final crea una línea en blanco
        # Mejora la separación visual en la consola

        return modelo
        # Retorna el objeto modelo para usarlo en otras funciones

    except Exception as e:
        # except captura cualquier error que ocurra en el bloque try
        # Exception es la clase base de todos los errores en Python
        # "as e" guarda el error en la variable e para usarla

        # Capturar cualquier error durante la carga del modelo
        print(f"❌ Error al cargar el modelo: {e}")
        # Muestra el mensaje de error específico que ocurrió
        # {e} se reemplaza por el mensaje del error

        sys.exit(1)
        # sys.exit() termina el programa inmediatamente
        # 1 es el código de salida: 0 = éxito, cualquier otro = error
        # Los códigos de error ayudan a identificar problemas en scripts automáticos


def transcribir_audio(modelo, ruta_audio, idioma=None):
    # Función que realiza la transcripción del audio
    # Recibe: modelo cargado, ruta del archivo, idioma (opcional)
    # idioma=None significa que si no se especifica, se detectará automáticamente

    """
    Transcribe un archivo de audio a texto usando el modelo de Whisper.

    Parámetros:
    -----------
    modelo : whisper.model.Whisper
        Modelo de Whisper previamente cargado
    ruta_audio : str
        Ruta al archivo de audio a transcribir
    idioma : str, opcional
        Código de idioma (ej: 'es', 'en', 'fr'). Si es None,
        Whisper detectará automáticamente el idioma

    Retorna:
    --------
    dict
        Diccionario con los resultados de la transcripción:
        - 'text': Texto transcrito completo
        - 'segments': Lista de segmentos con marcas de tiempo
        - 'language': Idioma detectado

    Ejemplos:
    ---------
    >>> resultado = transcribir_audio(modelo, "audio.mp3", "es")
    >>> print(resultado['text'])
    """

    print(f"🎤 Transcribiendo archivo: {ruta_audio}")
    # Informa al usuario qué archivo se está procesando
    # Útil cuando se procesan múltiples archivos

    print("   Por favor espere, esto puede tardar varios minutos...\n")
    # Mensaje importante: la transcripción puede ser lenta
    # Evita que el usuario piense que el programa se congeló

    try:
        # Bloque try para capturar errores durante la transcripción

        # Configurar opciones de transcripción
        opciones = {
            # Creamos un diccionario con las opciones de configuración
            # Los diccionarios almacenan pares clave-valor
            "language": idioma,
            # Define el idioma del audio
            # Si es None, Whisper detectará automáticamente
            # Ejemplos: 'es', 'en', 'fr', 'de'
            "task": "transcribe",
            # Define la tarea a realizar
            # 'transcribe': convierte audio a texto en el mismo idioma
            # 'translate': convierte audio a texto en inglés (traducción)
            "verbose": False,
            # Controla la cantidad de información mostrada durante el proceso
            # False: solo muestra lo esencial
            # True: muestra detalles técnicos de cada segmento
        }

        # Ejecutar la transcripción
        resultado = modelo.transcribe(ruta_audio, **opciones)
        # modelo.transcribe() es el método principal de Whisper
        # ruta_audio: archivo a procesar
        # **opciones: desempaqueta el diccionario en argumentos
        # Equivale a: modelo.transcribe(ruta_audio, language=idioma, task='transcribe', verbose=False)
        # El proceso puede tomar desde segundos hasta minutos dependiendo del modelo y archivo

        # Mostrar idioma detectado si no se especificó
        if not idioma:
            # Esta condición se ejecuta solo si idioma es None
            # Es decir, si no se especificó manualmente el idioma

            idioma_detectado = resultado.get("language", "desconocido")
            # resultado es un diccionario con las respuestas de Whisper
            # .get('language', 'desconocido') obtiene el valor de 'language'
            # Si no existe 'language', retorna 'desconocido'
            # Es más seguro que resultado['language'] que causaría error si no existe

            print(f"🌐 Idioma detectado: {idioma_detectado}\n")
            # Informa al usuario qué idioma detectó el modelo
            # Útil para verificar que la detección fue correcta

        print("✅ Transcripción completada exitosamente\n")
        # Mensaje de éxito que confirma que todo funcionó

        return resultado
        # Retorna el diccionario completo con todos los resultados
        # Incluye: texto completo, segmentos, idioma, etc.

    except Exception as e:
        # Captura cualquier error durante la transcripción
        # Pueden ocurrir errores por: archivo corrupto, falta de memoria, etc.

        print(f"❌ Error durante la transcripción: {e}")
        # Muestra el error específico al usuario

        sys.exit(1)
        # Termina el programa con código de error


def guardar_transcripcion(resultado, ruta_audio):
    # Función que guarda los resultados en un archivo de texto
    # resultado: diccionario con la transcripción
    # ruta_audio: ruta del archivo original (para generar nombre de salida)

    """
    Guarda la transcripción en un archivo de texto.

    Crea un archivo .txt con el mismo nombre que el audio original,
    incluyendo metadatos como fecha, hora y duración.

    Parámetros:
    -----------
    resultado : dict
        Diccionario con los resultados de transcribir_audio()
    ruta_audio : str
        Ruta del archivo de audio original (para generar nombre de salida)

    Retorna:
    --------
    str
        Ruta del archivo de texto generado

    Ejemplos:
    ---------
    >>> ruta_txt = guardar_transcripcion(resultado, "audio.mp3")
    >>> print(f"Guardado en: {ruta_txt}")
    """

    # Generar nombre del archivo de salida
    nombre_base = os.path.splitext(ruta_audio)[0]
    # os.path.splitext(ruta_audio) divide la ruta en (nombre, extensión)
    # Ejemplo: "mi_audio.mp3" -> ("mi_audio", ".mp3")
    # [0] selecciona solo el nombre sin extensión
    # nombre_base = "mi_audio"

    ruta_salida = f"{nombre_base}_transcripcion.txt"
    # Crea el nombre del archivo de salida
    # f"{...}" inserta el valor de nombre_base
    # Ejemplo: "mi_audio" -> "mi_audio_transcripcion.txt"
    # El archivo se guarda en la misma ubicación que el audio original

    # Obtener fecha y hora actual
    fecha_hora = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    # datetime.now() obtiene la fecha y hora actual
    # .strftime() formatea la fecha como string
    # "%Y-%m-%d %H:%M:%S" es el formato: año-mes-día hora:minuto:segundo
    # Ejemplo resultado: "2025-10-30 14:30:45"

    # Extraer información del resultado
    texto = resultado["text"]
    # Obtiene el texto completo transcrito
    # resultado['text'] accede al valor con clave 'text' del diccionario
    # Es el texto sin marcas de tiempo, todo junto

    idioma = resultado.get("language", "desconocido")
    # Obtiene el idioma detectado
    # .get() es más seguro que ['language'] porque no causa error si no existe
    # Si no existe 'language', retorna 'desconocido'

    # Calcular duración aproximada del audio (si disponible)
    segmentos = resultado.get("segments", [])
    # Obtiene la lista de segmentos
    # Cada segmento tiene: tiempo inicio, tiempo fin, y texto
    # Si no existe, retorna una lista vacía []

    duracion = segmentos[-1]["end"] if segmentos else 0
    # Calcula la duración total del audio
    # segmentos[-1] obtiene el último segmento (índice -1)
    # ['end'] obtiene el tiempo final del último segmento
    # "if segmentos else 0" es un operador ternario:
    #   si segmentos tiene elementos, usa segmentos[-1]['end']
    #   si segmentos está vacío, usa 0

    try:
        # Bloque try para capturar errores al escribir el archivo

        # Abrir archivo en modo escritura con codificación UTF-8
        with open(ruta_salida, "w", encoding="utf-8") as archivo:
            # open() abre o crea un archivo
            # ruta_salida: nombre del archivo
            # 'w': modo escritura (write) - sobrescribe si existe
            # encoding='utf-8': permite caracteres especiales (ñ, á, é, etc.)
            # "as archivo": asigna el archivo a la variable "archivo"
            # "with": cierra automáticamente el archivo al terminar el bloque

            # Escribir encabezado con metadatos
            archivo.write("=" * 70 + "\n")
            # "=" * 70 repite el caracter "=" 70 veces
            # Crea una línea decorativa: ======================================
            # + "\n" agrega un salto de línea al final
            # .write() escribe texto en el archivo

            archivo.write("TRANSCRIPCIÓN DE AUDIO A TEXTO\n")
            # Escribe el título del documento
            # \n al final crea una nueva línea

            archivo.write("=" * 70 + "\n\n")
            # Otra línea de separación
            # \n\n crea dos saltos de línea (una línea en blanco)

            archivo.write(f"Archivo fuente: {os.path.basename(ruta_audio)}\n")
            # os.path.basename() obtiene solo el nombre del archivo, sin la ruta
            # Ejemplo: "C:/Users/audio.mp3" -> "audio.mp3"
            # Escribe el nombre del archivo original

            archivo.write(f"Fecha de transcripción: {fecha_hora}\n")
            # Escribe la fecha y hora cuando se hizo la transcripción

            archivo.write(f"Idioma detectado: {idioma}\n")
            # Escribe el idioma que Whisper detectó

            archivo.write(f"Duración aproximada: {duracion:.2f} segundos\n")
            # {duracion:.2f} formatea el número con 2 decimales
            # Ejemplo: 123.456789 -> "123.46"
            # Escribe la duración total del audio

            archivo.write(f"Modelo utilizado: Whisper (OpenAI)\n")
            # Información sobre qué modelo se usó

            archivo.write("\n" + "=" * 70 + "\n\n")
            # Línea separadora con espacios en blanco

            # Escribir el texto transcrito
            archivo.write("TRANSCRIPCIÓN:\n\n")
            # Encabezado de la sección de transcripción

            archivo.write(texto.strip())
            # .strip() elimina espacios en blanco al inicio y final
            # Escribe el texto completo transcrito

            # Sección opcional: Transcripción con marcas de tiempo
            archivo.write("\n\n" + "=" * 70 + "\n")
            # Separador entre secciones

            archivo.write("TRANSCRIPCIÓN CON MARCAS DE TIEMPO:\n")
            # Título de la segunda sección

            archivo.write("=" * 70 + "\n\n")
            # Línea separadora

            # Escribir cada segmento con su marca de tiempo
            for segmento in segmentos:
                # Itera sobre cada elemento de la lista segmentos
                # "for ... in ..." es un bucle que se repite para cada segmento
                # segmento es una variable que contiene cada elemento en cada iteración

                inicio = segmento["start"]
                # Obtiene el tiempo de inicio del segmento en segundos
                # Ejemplo: 5.23 significa que empieza a los 5.23 segundos

                fin = segmento["end"]
                # Obtiene el tiempo de fin del segmento en segundos

                texto_seg = segmento["text"].strip()
                # Obtiene el texto de este segmento específico
                # .strip() elimina espacios innecesarios

                # Formato: [00:00 - 00:05] Texto del segmento
                archivo.write(f"[{inicio:6.2f}s - {fin:6.2f}s] {texto_seg}\n")
                # {inicio:6.2f} formatea el número:
                #   6 = ancho mínimo total (añade espacios si es necesario)
                #   .2f = 2 decimales
                # Ejemplo: [  5.23s -  10.45s] Hola mundo
                # Crea una línea por cada segmento con su tiempo y texto

        print(f"💾 Transcripción guardada en: {ruta_salida}")
        # Informa al usuario dónde se guardó el archivo
        # Se ejecuta solo si todo se escribió correctamente

        return ruta_salida
        # Retorna la ruta del archivo creado

    except Exception as e:
        # Captura errores al guardar el archivo
        # Pueden ocurrir por: permisos insuficientes, disco lleno, etc.

        print(f"❌ Error al guardar el archivo: {e}")
        # Muestra el error específico

        sys.exit(1)
        # Termina el programa con código de error


def mostrar_ayuda():
    # Función que muestra el manual de uso del programa
    # No recibe parámetros ni retorna valores
    # Solo imprime información en la consola

    """
    Muestra información de uso del programa.

    Imprime instrucciones sobre cómo usar el programa, ejemplos de uso,
    y lista de modelos disponibles.
    """

    print(
        """
╔════════════════════════════════════════════════════════════════════╗
║         SISTEMA DE TRANSCRIPCIÓN DE AUDIO A TEXTO                  ║
║                    Powered by Whisper (OpenAI)                     ║
╚════════════════════════════════════════════════════════════════════╝

USO:
    python transcriptor.py <archivo_audio> [modelo] [idioma]

PARÁMETROS:
    archivo_audio : Ruta al archivo de audio a transcribir (requerido)
    modelo        : Modelo de Whisper a usar (opcional, default: base)
    idioma        : Código de idioma (opcional, ej: es, en, fr)

MODELOS DISPONIBLES:
    tiny   : Más rápido, menor precisión (~1GB RAM, ~32x velocidad)
    base   : Balance recomendado (~1GB RAM, ~16x velocidad)
    small  : Buena precisión (~2GB RAM, ~6x velocidad)
    medium : Alta precisión (~5GB RAM, ~2x velocidad)
    large  : Máxima precisión (~10GB RAM, 1x velocidad)

EJEMPLOS:
    # Transcripción básica (usa modelo base, detecta idioma)
    python transcriptor.py mi_audio.mp3

    # Especificar modelo small
    python transcriptor.py mi_audio.mp3 small

    # Especificar español como idioma
    python transcriptor.py mi_audio.mp3 base es

    # Transcribir audio en inglés con modelo large
    python transcriptor.py interview.wav large en

FORMATOS SOPORTADOS:
    MP3, WAV, M4A, OGG, FLAC, WEBM, MP4

SALIDA:
    El programa genera un archivo de texto con el mismo nombre que el
    audio original, agregando el sufijo '_transcripcion.txt'

NOTA:
    La primera vez que uses un modelo, se descargará automáticamente.
    Los modelos más grandes ofrecen mejor precisión pero requieren más
    tiempo y recursos computacionales.
    """
    )
    # print("""...""") permite imprimir texto de múltiples líneas
    # Todo el texto entre """ y """ se imprime tal cual
    # Incluye espacios, saltos de línea, y formato
    # Es ideal para mostrar documentación o mensajes largos


# ============================================================================
# FUNCIÓN PRINCIPAL
# ============================================================================


def main():
    # Esta es la función principal que coordina todo el programa
    # Orquesta el flujo: verifica -> carga -> transcribe -> guarda

    """
    Función principal que coordina el flujo del programa.

    Esta función:
    1. Verifica los argumentos de línea de comandos
    2. Valida el archivo de audio
    3. Carga el modelo de Whisper
    4. Ejecuta la transcripción
    5. Guarda los resultados en un archivo de texto
    """

    # Banner del programa
    print("\n" + "=" * 70)
    # \n crea una línea en blanco al inicio
    # "=" * 70 crea una línea de 70 signos igual

    print(" SISTEMA DE TRANSCRIPCIÓN DE AUDIO A TEXTO".center(70))
    # .center(70) centra el texto en un espacio de 70 caracteres
    # Añade espacios a la izquierda y derecha para centrarlo

    print(" Powered by Whisper (OpenAI)".center(70))
    # Subtítulo también centrado

    print("=" * 70 + "\n")
    # Línea de cierre del banner con salto de línea

    # Verificar argumentos de línea de comandos
    if len(sys.argv) < 2 or sys.argv[1] in ["-h", "--help", "help"]:
        # len(sys.argv) cuenta cuántos argumentos se pasaron al programa
        # sys.argv es una lista: [nombre_programa, arg1, arg2, ...]
        # sys.argv[0] siempre es el nombre del script
        # Si len < 2 significa que no se pasó el archivo de audio
        # sys.argv[1] in [...] verifica si el primer argumento es ayuda

        mostrar_ayuda()
        # Llama a la función que muestra el manual de uso

        sys.exit(0)
        # Termina el programa con código 0 (éxito)
        # 0 indica terminación normal, no es un error

    # Extraer argumentos
    ruta_audio = sys.argv[1]
    # sys.argv[1] es el primer argumento: la ruta del archivo de audio
    # Ejemplo: si ejecutas "python script.py audio.mp3"
    # entonces ruta_audio = "audio.mp3"

    modelo_nombre = sys.argv[2] if len(sys.argv) > 2 else "base"
    # Operador ternario: condición if true else false
    # Si hay un segundo argumento (índice 2), úsalo como modelo
    # Si no hay segundo argumento, usa "base" por defecto
    # Ejemplo: "python script.py audio.mp3 small" -> modelo_nombre = "small"
    # Ejemplo: "python script.py audio.mp3" -> modelo_nombre = "base"

    idioma = sys.argv[3] if len(sys.argv) > 3 else None
    # Si hay un tercer argumento, úsalo como idioma
    # Si no, None (None significa que se detectará automáticamente)
    # Ejemplo: "python script.py audio.mp3 base es" -> idioma = "es"

    # Paso 1: Verificar que el archivo existe y es válido
    if not verificar_archivo(ruta_audio):
        # Llama a verificar_archivo() que retorna True o False
        # "not" invierte el resultado
        # Si verificar_archivo retorna False, este bloque se ejecuta

        sys.exit(1)
        # Termina el programa con error (código 1)
        # No continúa con los siguientes pasos

    # Paso 2: Cargar el modelo de Whisper
    modelo = cargar_modelo(modelo_nombre)
    # Llama a la función cargar_modelo con el nombre del modelo
    # Retorna el objeto modelo cargado en memoria
    # Lo guardamos en la variable "modelo" para usarlo después

    # Paso 3: Transcribir el audio
    resultado = transcribir_audio(modelo, ruta_audio, idioma)
    # Llama a transcribir_audio pasándole:
    #   - modelo: el modelo cargado previamente
    #   - ruta_audio: la ruta del archivo a transcribir
    #   - idioma: el código de idioma o None para auto-detección
    # Retorna un diccionario con el texto y segmentos transcritos
    # Lo guardamos en "resultado" para usar en el siguiente paso

    # Paso 4: Guardar la transcripción en un archivo
    ruta_salida = guardar_transcripcion(resultado, ruta_audio)
    # Llama a guardar_transcripcion pasándole:
    #   - resultado: el diccionario con la transcripción
    #   - ruta_audio: la ruta original (para generar nombre de salida)
    # Crea el archivo .txt con la transcripción
    # Retorna la ruta donde se guardó el archivo

    # Mensaje final de éxito
    print("\n" + "=" * 70)
    # Línea separadora con espacio en blanco antes

    print("✅ PROCESO COMPLETADO EXITOSAMENTE")
    # Mensaje grande de confirmación de éxito

    print("=" * 70)
    # Línea de cierre

    print(f"\n📄 Archivo de salida: {ruta_salida}")
    # Muestra la ruta completa del archivo generado
    # Útil para que el usuario sepa exactamente dónde encontrarlo

    print(f"📊 Total de palabras: {len(resultado['text'].split())}")
    # resultado['text'] obtiene el texto completo
    # .split() divide el texto en palabras (usa espacios como separador)
    # len() cuenta cuántas palabras hay
    # Ejemplo: "Hola mundo" -> ["Hola", "mundo"] -> len = 2

    print(
        f"⏱️  Duración procesada: {resultado.get('segments', [{}])[-1].get('end', 0):.2f} segundos\n"
    )
    # Esta línea calcula y muestra la duración total:
    # resultado.get('segments', [{}]) obtiene los segmentos o [{}] si no existe
    # [-1] obtiene el último elemento (último segmento)
    # .get('end', 0) obtiene el tiempo final o 0 si no existe
    # :.2f formatea el número con 2 decimales
    # \n al final crea una línea en blanco para mejor legibilidad


# ============================================================================
# PUNTO DE ENTRADA DEL PROGRAMA
# ============================================================================

if __name__ == "__main__":
    # Esta es una condición especial en Python
    # __name__ es una variable especial automática
    # Cuando ejecutas un archivo directamente: __name__ = "__main__"
    # Cuando importas un archivo como módulo: __name__ = nombre del archivo
    # Esta condición asegura que main() solo se ejecute cuando:
    #   - Se ejecuta el script directamente: python transcriptor.py
    # Y NO se ejecute cuando:
    #   - Se importa como módulo: import transcriptor

    """
    Punto de entrada del programa.

    Esta condición verifica si el script se está ejecutando directamente
    (no siendo importado como módulo) y en ese caso ejecuta la función main().
    """

    try:
        # Bloque try-except para capturar errores inesperados
        # Es la última línea de defensa contra errores no manejados

        main()
        # Ejecutar función principal
        # Aquí comienza todo el flujo del programa
        # Si main() se ejecuta sin errores, el programa termina normalmente

    except KeyboardInterrupt:
        # KeyboardInterrupt es un error especial
        # Ocurre cuando el usuario presiona Ctrl+C
        # Es la forma estándar de interrumpir un programa en ejecución
        # Este except captura específicamente esta interrupción

        # Capturar interrupción del usuario (Ctrl+C)
        print("\n\n⚠️  Proceso interrumpido por el usuario")
        # \n\n crea dos líneas en blanco para separar visualmente
        # Mensaje amigable informando que el usuario detuvo el programa
        # No es un error, es una acción intencional del usuario

        sys.exit(0)
        # Termina con código 0 (éxito)
        # No se considera un error porque fue intencional

    except Exception as e:
        # Este except captura CUALQUIER otro error no manejado
        # Exception es la clase base de todos los errores
        # Si llegamos aquí, es un error inesperado que no capturamos antes

        # Capturar cualquier error no manejado
        print(f"\n❌ Error inesperado: {e}")
        # Muestra el mensaje del error para ayudar a diagnosticar
        # {e} contiene la descripción del error que ocurrió

        sys.exit(1)
        # Termina con código 1 (error)
        # Indica que el programa falló de manera inesperada


# ============================================================================
# FIN DEL PROGRAMA
# ============================================================================
#
# RESUMEN DEL FLUJO DE EJECUCIÓN:
#
# 1. El programa se inicia cuando ejecutas: python transcriptor.py audio.mp3
# 2. Python carga todas las importaciones (whisper, sys, os, etc.)
# 3. Python define todas las funciones (pero NO las ejecuta aún)
# 4. Python llega a if __name__ == "__main__":
# 5. Como el script se ejecutó directamente, la condición es True
# 6. Se ejecuta main() dentro del bloque try
# 7. main() coordina todo el proceso:
#    a. Verifica argumentos y archivo
#    b. Carga el modelo de Whisper
#    c. Transcribe el audio
#    d. Guarda el resultado en archivo .txt
# 8. Si todo sale bien, el programa termina con éxito
# 9. Si hay un error, se captura y se muestra un mensaje apropiado
#
# ESTRUCTURA DE DATOS PRINCIPALES:
#
# sys.argv = ["transcriptor.py", "audio.mp3", "base", "es"]
#            [0]                 [1]          [2]     [3]
#
# resultado = {
#     'text': 'Texto completo transcrito...',
#     'segments': [
#         {'start': 0.0, 'end': 5.2, 'text': 'Primera frase'},
#         {'start': 5.2, 'end': 10.5, 'text': 'Segunda frase'},
#         ...
#     ],
#     'language': 'es'
# }
#
# VARIABLES CLAVE POR FUNCIÓN:
#
# verificar_archivo(ruta_audio):
#   - ruta_audio: string con la ubicación del archivo
#   - extensiones_validas: lista de strings con extensiones permitidas
#   - extension: string con la extensión del archivo actual
#   - return: True/False indicando si es válido
#
# cargar_modelo(nombre_modelo):
#   - nombre_modelo: string con el nombre del modelo ("tiny", "base", etc.)
#   - modelo: objeto Whisper cargado en memoria
#   - return: objeto modelo
#
# transcribir_audio(modelo, ruta_audio, idioma):
#   - modelo: objeto Whisper
#   - ruta_audio: string con ubicación del archivo
#   - idioma: string con código de idioma o None
#   - opciones: diccionario con configuración
#   - resultado: diccionario con transcripción y metadatos
#   - return: diccionario resultado
#
# guardar_transcripcion(resultado, ruta_audio):
#   - resultado: diccionario con transcripción
#   - ruta_audio: string con ubicación original
#   - nombre_base: string con nombre sin extensión
#   - ruta_salida: string con nombre del archivo a crear
#   - fecha_hora: string con timestamp
#   - texto: string con transcripción completa
#   - idioma: string con código de idioma
#   - segmentos: lista de diccionarios con segmentos
#   - duracion: float con segundos totales
#   - return: string con ruta del archivo creado
#
# main():
#   - ruta_audio: string del argumento 1
#   - modelo_nombre: string del argumento 2 o "base"
#   - idioma: string del argumento 3 o None
#   - modelo: objeto Whisper cargado
#   - resultado: diccionario con transcripción
#   - ruta_salida: string con ubicación del archivo creado
#
# ============================================================================
# NOTAS ADICIONALES SOBRE EL CÓDIGO:
#
# CODIFICACIÓN UTF-8:
# - Permite usar caracteres especiales: ñ, á, é, í, ó, ú, ü, ¿, ¡
# - Esencial para español y otros idiomas no ingleses
# - Se especifica al inicio del archivo y al abrir archivos
#
# MANEJO DE ERRORES:
# - try-except captura errores para evitar crashes
# - Cada función crítica tiene su propio try-except
# - Los errores se muestran con mensajes claros al usuario
# - sys.exit(1) termina el programa con código de error
# - sys.exit(0) termina el programa sin error
#
# F-STRINGS (f"..."):
# - Forma moderna de formatear strings en Python 3.6+
# - Permite insertar variables directamente: f"Hola {nombre}"
# - Soporta expresiones: f"Resultado: {2 + 2}"
# - Soporta formato: f"Número: {valor:.2f}" (2 decimales)
#
# DICCIONARIOS:
# - Estructura clave-valor: {'clave': 'valor'}
# - Acceso: dict['clave'] o dict.get('clave', default)
# - get() es más seguro, no causa error si la clave no existe
#
# LISTAS:
# - Colección ordenada: [elemento1, elemento2, ...]
# - Acceso por índice: lista[0], lista[-1] (último)
# - Iteración: for elemento in lista:
# - Operaciones: append(), len(), in, split(), join()
#
# OPERADORES IMPORTANTES:
# - and, or, not: lógica booleana
# - in, not in: pertenencia en colecciones
# - **: desempaquetado de diccionarios
# - *: repetición de strings/listas o desempaquetado
#
# BUENAS PRÁCTICAS APLICADAS:
# - Comentarios claros y abundantes
# - Nombres descriptivos de variables y funciones
# - Funciones con una sola responsabilidad
# - Validación de entradas
# - Manejo robusto de errores
# - Mensajes informativos al usuario
# - Documentación con docstrings
# - Código organizado en secciones lógicas
#
# ============================================================================
