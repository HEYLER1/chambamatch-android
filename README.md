# ChambaMatch Android — empleos según tu perfil

App autónoma en **Kotlin y Jetpack Compose** para encontrar trabajos afines, comparar sus requisitos y organizar tus postulaciones. Funciona en **Android 8 o posterior**, sin servidor ni computadora, con el perfil guardado en tu celular.

**Versión 2.13.0 · Android job finder · job matching · employment tracker**

**[Descargar APK 2.13.0](https://github.com/HEYLER1/chambamatch-android/raw/refs/heads/main/apk/ChambaMatch-2.13.0.apk)** · [Guía de uso](docs/GUIA.md) · [Investigación](REFERENCIAS.md) · [Historial](docs/HISTORIAL.md)

## Novedades de 2.13.0

- **Inicio sin esperar al análisis completo:** primero muestra ofertas locales y deja el recálculo en segundo plano, con la navegación disponible.
- **Aperturas siguientes con vista guardada:** recupera hasta 40 recomendaciones ya evaluadas. Los anuncios completos permanecen guardados.
- **Primera apertura sin caché:** prepara coincidencias preliminares a partir de hasta 200 anuncios guardados. La etiqueta **Actualizando requisitos…** indica que la evaluación completa aún está pendiente.
- **Menos trabajo repetido:** reutiliza patrones y texto normalizado, evita evaluar dos veces el mismo perfil y no acumula refrescos periódicos durante la preparación.
- **Filtros sin bloquear el arranque:** cambiar los filtros puede cancelar el recálculo anterior; el catálogo de países y regiones se carga de forma independiente.

Instala esta APK encima de la versión anterior. **No necesitas borrar datos ni desinstalar.** Se conservan tu perfil, anuncios, favoritos y seguimiento. El inicio se probó en emulador con 600 anuncios; el tiempo real depende de tu celular y sus datos guardados.

## Instalar y empezar

1. Descarga e instala la APK. Si tienes una versión anterior, instala encima **sin desinstalar** para conservar tu perfil, ofertas y seguimiento. La APK utiliza firma de prueba.
2. Completa el formulario inicial: trabajo deseado, país y región, experiencia y educación. **Secundaria** no pide carrera; **Técnica** y **Universitaria** muestran carrera y situación académica. Habilidades, idiomas y ciclo son opcionales.
3. Pulsa **Ver trabajos**. Tu información queda guardada; puedes cambiarla en **Perfil → Guardar**.
4. En **Inicio**, revisa recomendaciones, guarda ofertas o marca **Me interesa**. En **Seguimiento**, organiza requisitos, fechas y estado de cada postulación.
5. Para recibir avisos, activa **Perfil → Avisarme de mejores ofertas en mi ubicación** y acepta el permiso de Android.

## Recomendaciones flexibles

Basta una coincidencia de **carrera, habilidad o requisito compatible** para que una oferta pueda aparecer en Inicio. No exige alcanzar 80 % ni 90 %, ni cumplir todos los requisitos.

Por ejemplo, si estudias Ingeniería de Software y Sistemas y un anuncio admite estudiantes pero pide cinco años de experiencia, puede recomendarlo por la coincidencia académica. Los años que te faltan siguen visibles como **brecha**: recomendar no significa acreditar todos los requisitos.

- Compara cualquiera de los términos de una carrera compuesta, también dentro de la descripción.
- Reconoce familias como **software, sistemas, computación, informática y desarrollo**, además de otras áreas profesionales.
- Usa relaciones entre disciplinas, como administración y sistemas, con menos peso que una coincidencia directa. No presume equivalencia entre títulos.
- Ordena por semejanza con tu perfil y ajuste a requisitos. Tus valoraciones aportan aprendizaje local.
- Incluye oportunidades de **otras regiones del país elegido** y otros tipos de contrato. La región seleccionada en Buscar no restringe las recomendaciones de Inicio.

En **Buscar → Más opciones**, puedes activar **Exigir todos los requisitos comprobados** para una búsqueda estricta; mantén **Ajustar a mi perfil** activado para aplicar esa evaluación.

## Países y fuentes

Selecciona entre **250 países y territorios**, incluido Brasil, sus regiones o **Cualquier región**. También puedes elegir **Todo el mundo** y modalidad remota.

| Fuente | Cobertura |
| --- | --- |
| LinkedIn | Listados y descripciones públicos, según disponibilidad en el país elegido. |
| Prácticas.pe | Prácticas en Perú. |
| Convocatorias de Trabajo | Convocatorias y oportunidades en Perú. |
| Añadir una oferta | Pega manualmente un anuncio para analizarlo y hacer seguimiento. |

La cobertura es parcial. Las fuentes pueden bloquear consultas, omitir descripciones o no devolver resultados. Seleccionar un país no garantiza anuncios. Un empleo remoto puede exigir residencia o permiso de trabajo.

## Avisos de mejores ofertas

Los avisos usan la **ubicación guardada**, sin solicitar GPS. Con una región seleccionada, comparan ofertas de esa región; sin región, abarcan el país elegido.

La primera revisión establece una referencia sin notificar todo lo existente. Después avisan de una oferta **nueva y con mayor semejanza que las ofertas vigentes ya revisadas** en esa ubicación. Guardan los identificadores revisados para evitar repeticiones. Una oferta vencida no bloquea las futuras alertas; cambiar perfil o ubicación establece una nueva referencia.

No avisan por ofertas rechazadas, cerradas o vencidas, ni por otra región o una ubicación desconocida cuando elegiste región. Al tocar el aviso se abre el anuncio original; las diferencias de requisitos siguen indicadas. Puedes desactivarlos en Perfil.

La revisión se programa **aproximadamente cada hora**, con Internet y batería suficiente, incluso con la app cerrada normalmente. Android puede aplazarla: **no son avisos instantáneos**. Las búsquedas manuales también comprueban nuevas mejoras. Consulta la documentación de [permisos de notificaciones](https://developer.android.com/develop/ui/compose/notifications/notification-permission) y [tareas periódicas de Android](https://developer.android.com/reference/android/app/job/JobInfo.Builder#setPeriodic(long)).

## Pantallas y seguimiento

| Apartado | Función |
| --- | --- |
| Inicio | Ofertas semejantes al perfil guardado. Desliza hacia abajo desde el cuarto superior, con la lista ya arriba, para recargar. |
| Buscar | Filtros de cargo, país, región, modalidad y tipo; resultados debajo del formulario. |
| Seguimiento | Ofertas guardadas o marcadas Me interesa, cierres, requisitos preparados y estados Pendiente, Preparando, Postulada o Descartada. |
| Perfil | Datos básicos, opciones adicionales, avisos, importación de ofertas y copias de seguridad. |

Las consultas de nuevas ofertas se realizan después de mostrar la pantalla. Las fuentes se consultan en paralelo, con un presupuesto de **20 segundos por fuente** y **7 segundos por petición HTTP**. La red y el procesamiento pueden añadir tiempo; se conservan los resultados parciales. Estos límites de consulta no son una promesa del tiempo de arranque ni de disponibilidad de anuncios.

Las tarjetas resumen empresa, cargo, ubicación, sueldo y cierre. **Requisitos** despliega la evaluación y descripción. En Seguimiento puedes revisar fechas en las fuentes y conservar los datos anteriores si una consulta falla. Marcar un requisito como preparado no acredita que lo cumplas.

<details>
<summary>Capturas de referencia de la versión 2.9.0</summary>

| Inicio | Buscar |
| --- | --- |
| <img src="screenshots/inicio-2.9.0.png" width="280" alt="Inicio de ChambaMatch 2.9.0 con ofertas ficticias de prueba"> | <img src="screenshots/buscar-2.9.0.png" width="280" alt="Filtros de búsqueda de ChambaMatch 2.9.0"> |

Estas capturas contienen datos ficticios y muestran una versión anterior; no representan el formulario ni los avisos actuales.

</details>

## Datos y evaluación

El perfil, ofertas, valoraciones, agenda y estado de avisos se guardan en el celular. El análisis local y la consulta de datos guardados funcionan sin conexión. Internet es necesario para obtener nuevos anuncios y abrir sus enlaces. **Mis datos** permite exportar y restaurar una copia de perfil, anuncios, valoraciones y seguimiento.

La compatibilidad combina reglas de extracción, un catálogo de carreras relacionadas y regresión logística local; no utiliza un modelo semántico preentrenado ni reconoce todos los requisitos. Conserva frases de la descripción como evidencia y muestra condiciones desconocidas por confirmar. Revisa siempre las bases antes de postular.

El repositorio y la APK no incluyen tu perfil ni tus ofertas personales. Las copias personales, claves de firma, configuración local y archivos de compilación quedan fuera del control de versiones.

## Desarrollo y pruebas

Abre la raíz del repositorio en Android Studio. El proyecto usa Android SDK 37, Build Tools 36.0.0, AGP 9.4.1, Gradle 9.6.0 y compilador Compose 2.2.10. Configura un JDK compatible; el código compila con destino Java 17. Incluye Gradle Wrapper.

```sh
./gradlew assembleDebug testDebugUnitTest lintDebug
```

Con un dispositivo o emulador, prueba la programación y desactivación de avisos y la escritura compartida entre app y servicio:

```sh
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=pe.chambamatch.AlertPlatformTest
```

Para ejecutar la suite instrumentada completa:

```sh
./gradlew connectedDebugAndroidTest
```

Las consultas reales son optativas y requieren Internet:

```sh
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=pe.chambamatch.LiveSourcesTest -Pandroid.testInstrumentationRunnerArguments.liveSources=true
```

**Validación de 2.13.0:** compilación y lint aprobados; **59 pruebas unitarias y 15 instrumentadas aprobadas**: 2 de arranque y navegación con 600 anuncios, y 13 de almacenamiento. Se comprobó la vista de inicio de hasta 40 tarjetas, la conservación de favoritos en las coincidencias preliminares y el guardado de perfil, anuncios y seguimiento.

Para repetir las pruebas de arranque:

```sh
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=pe.chambamatch.StartupTest
```

La comprobación de avisos de 2.12.0 también validó su programación y cancelación, la no repetición y el acceso compartido al almacenamiento. Las pruebas con fuentes simuladas y emulador no acreditan cobertura actual de los portales ni tiempos idénticos en todos los celulares.

La APK generada está en `app/build/outputs/apk/debug/app-debug.apk`; la publicada en [apk/ChambaMatch-2.13.0.apk](apk/ChambaMatch-2.13.0.apk). Conserva el identificador `pe.chambamatch` para actualizar las versiones anteriores.

## Licencias y versiones anteriores

Código bajo [Apache License 2.0](LICENSE). El catálogo derivado de [Countries States Cities Database](https://github.com/dr5hn/countries-states-cities-database) incluye 250 países y territorios y 5.317 nombres de regiones bajo **ODbL 1.0**, con [licencia](app/src/main/assets/world-regions-LICENSE.txt) y [atribución](app/src/main/assets/world-regions-NOTICE.txt) incluidas.

Consulta el [historial de versiones](docs/HISTORIAL.md). La versión web anterior está en [peru-job-finder](https://github.com/HEYLER1/peru-job-finder).
