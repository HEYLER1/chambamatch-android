# Historial de ChambaMatch Android

Estas notas describen versiones anteriores. Consulta el [README](../README.md) para el funcionamiento actual de la versión 2.12.0.

## Validación de 2.5.0

Validación del motor de 2.5.0 el 6 de octubre de 2026: **47 pruebas unitarias y 13 instrumentadas locales aprobadas**, compilación y lint aprobados en Android 17. Las cuatro pruebas optativas de red se omitieron en esa validación. Se probaron requisitos, brechas obligatorias, deseables, seguimiento fuera de filtros, fechas, actualización de descripciones, bloqueo sin pérdida de datos, aprendizaje reversible y copias de seguridad.

### Validación de 2.6.0

El 12 de octubre de 2026 pasaron **47 pruebas unitarias y 14 instrumentadas locales**, además de compilación y lint en Android 17. La nueva prueba inicia la app con dos ofertas ficticias guardadas y verifica que aparecen en Inicio antes de abrir Buscar, sin realizar consultas de red. También comprueba que los filtros y el botón de búsqueda están en Buscar y que se puede volver a Inicio conservando los resultados. Las cuatro pruebas optativas de red se omitieron.

## Historial: recomendaciones por perfil — 2.7.0 (reemplazado en 2.8.0)

Inicio muestra exclusivamente ofertas con **al menos 80% de afinidad estimada**, descripción disponible y requisitos obligatorios sin brechas ni datos pendientes de confirmar. Se evalúan con el perfil guardado, sin convertir las palabras de una búsqueda en experiencia o habilidades del candidato. No se inflan las puntuaciones para llenar la pantalla. Las ofertas con menor afinidad siguen disponibles en los resultados de Buscar. Las preferencias de país, región y fuentes siguen aplicándose.

Completa Perfil y pulsa **Guardar perfil**: carrera, habilidades, experiencia y preferencias se conservan en el archivo privado del celular y las recomendaciones se recalculan. La prueba de reinicio verifica carrera, habilidades y meses de experiencia. Validación: compilación y lint aprobados, 48 pruebas unitarias y 14 instrumentadas locales aprobadas; consultas optativas de red omitidas.

## Versión 2.8.0: semejanza y recarga por gesto

Las recomendaciones se ordenan por afinidad con la carrera, los cargos y las habilidades del **perfil guardado**, sin exigir 80% ni 90%. Las ofertas relacionadas con requisitos por confirmar o brechas siguen visibles, con sus evidencias y advertencias; semejanza no significa cumplir todos los requisitos. Se excluyen ofertas cerradas o ajenas a tus preferencias de ubicación y fuente.

Inicio contiene sólo las tarjetas y la navegación. La recarga se realiza **deslizando hacia abajo** y consulta utilizando el perfil, conservando los filtros guardados de Buscar. El desplazamiento por la lista carga más tarjetas automáticamente. Los avisos detallados de fuentes se consultan en Buscar → Más filtros y fuentes.

Antes de mostrar Inicio se cargan el catálogo, el perfil, las ofertas y su clasificación. Si hay ofertas semejantes guardadas, se muestran sin esperar una consulta de red. Si hay perfil y faltan recomendaciones, se intenta una consulta de hasta 12 segundos; si la fuente no responde, la app termina la carga sin inventar anuncios. Durante esta preparación aparece el logo y un indicador de progreso. Sin perfil, el icono central permite completarlo.

Validación final de 2.8.0: compilación, lint, **50 pruebas unitarias y 16 instrumentadas locales aprobadas** en Android 17. Se verificó el gesto de deslizar para recargar, la ausencia de cabeceras y botón Actualizar, la carga de ofertas guardadas, las recomendaciones sin umbral de 80%, el orden por semejanza independiente del cumplimiento de experiencia y la conservación de las preferencias de búsqueda. Las cuatro pruebas optativas de red se omitieron. La captura de Inicio contiene ofertas ficticias utilizadas exclusivamente en pruebas.

## Ajustes de 2.9.0

La recarga requiere iniciar el gesto en el cuarto superior de Inicio, con la lista ya situada arriba y sin desplazamiento en curso. Un gesto que empieza con la lista desplazada no activa la recarga aunque llegue al principio; arrastrar desde el centro tampoco la inicia. El desplazamiento normal y la carga de más tarjetas permanecen independientes de la consulta de fuentes.

Se eliminan la marca superior y los párrafos repetidos de los formularios. Los controles usan etiquetas breves: Más opciones, Ajustar a mi perfil, Experiencia (meses), Revisar fechas y Mis datos. Se conservan los requisitos, las advertencias sobre permisos de trabajo, el significado de la preparación de documentos y la confirmación al restaurar una copia.

Validación de 2.9.0: compilación, lint, 50 pruebas unitarias y 18 instrumentadas locales aprobadas en Android 17. Se comprueba la recarga desde arriba, que un gesto iniciado en el centro no la active y que volver al inicio mientras se desplaza una lista tampoco la active. Las consultas optativas de red se omitieron. Las capturas contienen ofertas ficticias de prueba.


## Cambios de 2.10.0

El arranque lee los datos locales sin esperar consultas de Internet. Si faltan recomendaciones, las busca después de mostrar la pantalla. Las tres fuentes pueden consultarse en paralelo, con un presupuesto de 20 segundos por fuente y 7 segundos por petición HTTP; se conservan los resultados parciales al agotarse el tiempo. La red y el procesamiento del dispositivo pueden añadir tiempo: no se garantiza recibir anuncios cuando una fuente bloquea o no responde. Cambiar un filtro cancela la búsqueda anterior y aplica el filtro local.

El perfil básico pide trabajo deseado, ubicación, experiencia mediante selección y educación (secundaria, técnica o universitaria). La carrera y situación aparecen para estudios técnicos o universitarios; habilidades, idiomas y ciclo quedan en Datos opcionales. El nivel educativo se compara con requisitos explícitos y el ajuste a requisitos influye en el orden de las recomendaciones.


## Cambios de 2.11.0

Inicio recomienda con una coincidencia de carrera, habilidad o requisito comprobado, aunque existan otros requisitos pendientes o no cumplidos. Por ejemplo, ser estudiante puede bastar para mostrar una oportunidad que exige cinco años de experiencia: el requisito de experiencia sigue marcado como brecha. La búsqueda estricta sólo se aplica al activar Exigir todos los requisitos comprobados.

Las recomendaciones y sus consultas abarcan otras regiones del país elegido y otros tipos de contrato. El filtro de región de Buscar permanece independiente. Las carreras compuestas se comparan por cualquiera de sus términos, también en la descripción; un catálogo de familias y relaciones reconoce sistemas, software, computación, informática y desarrollo, además de áreas de administración, salud, educación, ingeniería y otras. Las relaciones entre disciplinas son señales más débiles y no acreditan equivalencia de títulos. Las consultas de descubrimiento incluyen términos alternativos; las fuentes pueden limitar los resultados.

## 2.12.0

Avisos opcionales de nuevas ofertas con mayor coincidencia en la ubicación guardada, revisión periódica con JobScheduler, permiso de notificaciones, deduplicación y sincronización del almacenamiento entre la app y el servicio. La referencia se ajusta cuando vencen las ofertas o cambia el perfil o la ubicación.

## 2.13.0

Inicio con una vista evaluada de hasta 40 recomendaciones, o coincidencias preliminares mientras se prepara la primera caché. Análisis fuera del bloqueo de almacenamiento, patrones de extracción reutilizados y normalización del texto por cláusula en lugar de por habilidad. Se evita evaluar dos veces el mismo perfil y acumular refrescos periódicos. Los recálculos admiten cancelación y no sobrescriben cambios posteriores de filtros. El catálogo de ubicaciones se carga independientemente de esas cancelaciones.
