# ChambaMatch Android — empleos según tu perfil

App autónoma en **Kotlin y Jetpack Compose** para encontrar trabajos afines, comparar sus requisitos y organizar tus postulaciones. Funciona en **Android 8 o posterior**, sin servidor ni computadora, con el perfil guardado en tu celular.

**Versión 2.13.0 · Android job finder · job matching · employment tracker**

**[Descargar APK 2.13.0](https://github.com/HEYLER1/chambamatch-android/raw/refs/heads/main/apk/ChambaMatch-2.13.0.apk)** · [Guía de uso](docs/GUIA.md) · [Investigación](REFERENCIAS.md) · [Historial](docs/HISTORIAL.md)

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

El arranque muestra una vista local de hasta 40 recomendaciones sin esperar el análisis completo ni una búsqueda de Internet. En la primera actualización sin caché muestra coincidencias preliminares de hasta 200 anuncios guardados, marcadas como requisitos en actualización; después las sustituye por la evaluación completa. El análisis reutiliza patrones y texto normalizado, y se cancela al cambiar los filtros. Si faltan recomendaciones, consulta después de mostrar la pantalla. Las fuentes se consultan en paralelo, con un presupuesto de **20 segundos por fuente** y **7 segundos por petición HTTP**. La red y el procesamiento pueden añadir tiempo; se conservan los resultados parciales. Cambiar un filtro detiene la búsqueda anterior.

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

**Validación de avisos en 2.12.0:** compilación y lint aprobados; **59 pruebas unitarias y 2 instrumentadas de avisos aprobadas**. Cubren recomendaciones, fuentes simuladas, comparación por ubicación, no repetición, ofertas vencidas, programación y cancelación del trabajo periódico y conservación de datos entre instancias. No constituyen una validación de cobertura actual de los portales ni de entregas instantáneas en todos los dispositivos.

La APK generada está en `app/build/outputs/apk/debug/app-debug.apk`; la publicada en [apk/ChambaMatch-2.13.0.apk](apk/ChambaMatch-2.13.0.apk). Conserva el identificador `pe.chambamatch` para actualizar las versiones anteriores.

## Licencias y versiones anteriores

Código bajo [Apache License 2.0](LICENSE). El catálogo derivado de [Countries States Cities Database](https://github.com/dr5hn/countries-states-cities-database) incluye 250 países y territorios y 5.317 nombres de regiones bajo **ODbL 1.0**, con [licencia](app/src/main/assets/world-regions-LICENSE.txt) y [atribución](app/src/main/assets/world-regions-NOTICE.txt) incluidas.

Consulta el [historial de versiones](docs/HISTORIAL.md). La versión web anterior está en [peru-job-finder](https://github.com/HEYLER1/peru-job-finder).


## Corrección de arranque en 2.13.0

La pantalla y la navegación se muestran antes de recalcular el catálogo. Una vista privada de recomendaciones ya evaluadas acelera las aperturas siguientes; si todavía no existe, se muestran coincidencias preliminares con requisitos pendientes de análisis. Los anuncios completos se conservan. El recálculo no mantiene bloqueado el acceso al archivo y el refresco periódico no acumula evaluaciones mientras la preparación sigue activa. Las consultas de Internet y la configuración de avisos quedan después de mostrar la pantalla.

Se prueba el arranque y la navegación con 600 anuncios guardados, y que la vista de inicio contiene como máximo 40 tarjetas sin volver a evaluar todo el catálogo para mostrarlas. Las mediciones en emulador no garantizan un tiempo de arranque idéntico en cada celular.

Validación de 2.13.0: compilación y lint aprobados, 59 pruebas unitarias, 2 pruebas de arranque con 600 anuncios y 13 de almacenamiento aprobadas. Se conserva el contenido completo del archivo personal y los favoritos en la vista preliminar.
