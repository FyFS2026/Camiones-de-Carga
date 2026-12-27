# CARGA TRUCK 2.44-beta
Proyecto WebView de pruebas. Mismo HTML autocontenido que index.html en la raíz.
- applicationId: com.andobas.camiones. Mantener firma original.
- versionCode 244, versionName 2.44-beta. Verificar que el código supere el último publicado.
- Java 17, Gradle 8.9, SDK 35, minSdk 23.
- El permiso VIBRATE y el puente CargoHaptics se incorporan en Android; copiar también MainActivity.java y AndroidManifest.xml, no solamente el index.
- No compilado ni probado en dispositivo en este entorno. No se generó APK ni AAB.
- Google Play Games, Billing, AdMob, autenticación y servidor todavía requieren configuración y validación reales. Consultar PENDIENTES_E_INSTRUCCIONES.md.
- V2.42: permite extender la ventana a la zona de la cámara y notifica la altura segura al HTML; incorpora vibración de descarga y compra. Verificar en Android real.

- V2.43: pulsación táctil de 65 ms, descarga automática de 55 ms, amplitud nativa 220 cuando está soportada, y secuencia de victoria al abrir la felicitación. La vibración de camión completo se conserva. Probar con el hardware del teléfono; reemplazar MainActivity.java además del HTML.

- V2.44 B05: copia exacta del HTML B04, con camiones de 5 plazas, cubos uniformes, dificultad y pantallas sociales. Es una integracion de fuentes provisional; siguen pendientes portada, objetivo geometrico del 90%, auditoria integral y servicios reales. No ejecutar la tarea CI de compilacion sin autorizacion.

- V2.44 B06: ocupacion visual global y recorrido de entrada/salida limitado por muelles y banda; fuentes sincronizadas con el HTML raiz. Ver resultados y limitaciones en Pruebas_V2.44/AVANCE_B06.md. Pendiente geometria 90%, portada limpia, servidor y pruebas finales.
