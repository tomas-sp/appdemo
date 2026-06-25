# shopdemo — app dummy para testear el analista de crashes

Una mini app de tienda (Android / Kotlin) con **4 bugs plantados a propósito**.
No está pensada para correr todavía: sirve como material de prueba para
validar el motor de análisis (la "caja coral" del pipeline).

## Estructura

```
app/src/main/java/com/example/shopdemo/
├── model/Models.kt          # data classes (User, Address, CartItem, Money)
├── data/Repositories.kt     # UserRepository (causa del bug #1) y CartRepository (bug #2)
├── checkout/CheckoutService.kt  # bugs #1, #3 y #4
└── MainActivity.kt          # botones que disparan cada crash
STACK_TRACES.md              # los 4 crashes que produce cada bug + hoja de respuestas
```

## Cómo testear el cerebro AHORA (sin instalar nada)

1. Abrí `STACK_TRACES.md` y elegí un crash (empezá por el #1, es el más interesante).
2. En una conversación nueva con Claude, pegá:
   - el stack trace elegido, y
   - el contenido de los archivos `.kt` que aparecen en ese trace.
3. Pedile algo como:
   *"Sos un analista de crashes. Con este stack trace y este código, explicame
   la causa raíz, el archivo y línea exactos, el impacto y cómo arreglarlo.
   Devolvelo como un postmortem corto."*
4. Compará la respuesta con la "causa raíz real" anotada al final de cada crash.

El bug #1 es el más valioso para probar: el crash aparece en
`CheckoutService.kt` pero la causa real vive en `Repositories.kt`. Si el
análisis detecta esa dependencia entre archivos, vas por buen camino.

## Más adelante (cuando pruebes la INGESTA real)

Para tener crashes reales entrando por Crashlytics necesitás una app que
corra. Ahí, en vez de escribirla desde cero, lo más rápido es clonar el
sample oficial de Firebase (quickstart de Crashlytics) y conectarlo a tu
propio proyecto Firebase. Te puedo guiar paso a paso cuando llegues a esa etapa.
