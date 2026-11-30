# Ejecuciones del pipeline (CI Pipeline)

Repositorio: https://github.com/TSCD-Fabio-Arteaga/prac-9-integracion-continua-github-actions

| Ejecucion | Evento | Resultado | Enlace |
|---|---|---|---|
| #1 version inicial del cookbook | push master | FALLA en `build`: JaCoCo `check` con 33 % < 80 % | https://github.com/TSCD-Fabio-Arteaga/prac-9-integracion-continua-github-actions/actions/runs/46507676588 |
| #2 con tests nuevos | push master | OK, pero `coverage-check` es un falso positivo (`grep` de `<line-rate>` no encuentra nada) | https://github.com/TSCD-Fabio-Arteaga/prac-9-integracion-continua-github-actions/actions/runs/46508351948 |
| #3 umbral corregido (correcta) | push master | OK, `Coverage meets the threshold: 100.00%` | https://github.com/TSCD-Fabio-Arteaga/prac-9-integracion-continua-github-actions/actions/runs/46508719783 |
| #4 umbral 101 | workflow_dispatch | FALLA a proposito: `Coverage below threshold: 100.00%` | https://github.com/TSCD-Fabio-Arteaga/prac-9-integracion-continua-github-actions/actions/runs/46508929356 |
| #5 R2 matriz + R3 (correcta) | push master | OK, 4 combinaciones SO x JDK, 2 artefactos | https://github.com/TSCD-Fabio-Arteaga/prac-9-integracion-continua-github-actions/actions/runs/46509454606 |
| #6 R3 en rama `prueba-r3` | workflow_dispatch | OK, el paso "Publicar resumen..." se omite (skipped) | https://github.com/TSCD-Fabio-Arteaga/prac-9-integracion-continua-github-actions/actions/runs/46509785083 |

Artefactos de la ejecucion #5: `coverage-report` (informe JaCoCo HTML/XML/CSV) y `pathfinder-1.0-jar`.
Descarga: `gh run download 46509454606 --repo TSCD-Fabio-Arteaga/prac-9-integracion-continua-github-actions`
