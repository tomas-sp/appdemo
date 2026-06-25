# Stack traces de la app dummy

Estos son los crashes que produce cada botón de la app. Son del estilo
exacto que vas a recibir desde Firebase Crashlytics (Android / Kotlin).

Para probar el "cerebro": copiá UN stack trace + los archivos de código
relevantes y pedile a Claude el postmortem. Después comparás con la
"causa raíz real" que está anotada al final de cada uno (no se la muestres
a Claude — es tu hoja de respuestas).

---

## Crash #1 — NullPointerException (checkout de invitado)

```
Fatal Exception: java.lang.NullPointerException: Attempt to read field 'zipCode' on a null object reference in method 'com.example.shopdemo.model.Address com.example.shopdemo.model.User.getShippingAddress()'
       at com.example.shopdemo.checkout.CheckoutService.calculateShipping(CheckoutService.kt:24)
       at com.example.shopdemo.checkout.CheckoutService.computeTotal(CheckoutService.kt:16)
       at com.example.shopdemo.MainActivity.onCheckoutClicked(MainActivity.kt:33)
       at com.example.shopdemo.MainActivity.onCreate$lambda$0(MainActivity.kt:25)
       at android.view.View.performClick(View.java:7659)
       at android.view.View.performClickInternal(View.java:7636)
       at android.view.View.access$3700(View.java:835)
       at android.os.Handler.handleCallback(Handler.java:938)
       at android.os.Looper.loop(Looper.java:223)
       at android.app.ActivityThread.main(ActivityThread.java:7656)
```
Custom keys: screen = checkout

> Causa raíz real: UserRepository.currentUser() devuelve un usuario invitado
> con shippingAddress = null. El crash aparece en CheckoutService pero el
> origen está en otro archivo (Repositories.kt). Esto testea si el análisis
> sigue la dependencia entre archivos.

---

## Crash #2 — IndexOutOfBoundsException (índice viejo)

```
Fatal Exception: java.lang.IndexOutOfBoundsException: Index 5 out of bounds for length 2
       at java.util.ArrayList.get(ArrayList.java:434)
       at com.example.shopdemo.data.CartRepository.getItemAt(Repositories.kt:44)
       at com.example.shopdemo.MainActivity.onRemoveItemClicked(MainActivity.kt:40)
       at com.example.shopdemo.MainActivity.onCreate$lambda$1(MainActivity.kt:26)
       at android.view.View.performClick(View.java:7659)
       at android.os.Handler.handleCallback(Handler.java:938)
       at android.os.Looper.loop(Looper.java:223)
       at android.app.ActivityThread.main(ActivityThread.java:7656)
```
Custom keys: screen = checkout

> Causa raíz real: getItemAt() no valida el índice y MainActivity pasa un
> índice obsoleto (5) cuando el carrito ya solo tiene 2 ítems.

---

## Crash #3 — NumberFormatException (cupón no numérico)

```
Fatal Exception: java.lang.NumberFormatException: For input string: "ER"
       at java.lang.Integer.parseInt(Integer.java:615)
       at java.lang.Integer.parseInt(Integer.java:650)
       at com.example.shopdemo.checkout.CheckoutService.applyCoupon(CheckoutService.kt:31)
       at com.example.shopdemo.MainActivity.onApplyCouponClicked(MainActivity.kt:46)
       at com.example.shopdemo.MainActivity.onCreate$lambda$2(MainActivity.kt:27)
       at android.view.View.performClick(View.java:7659)
       at android.os.Handler.handleCallback(Handler.java:938)
       at android.os.Looper.loop(Looper.java:223)
       at android.app.ActivityThread.main(ActivityThread.java:7656)
```
Custom keys: screen = checkout

> Causa raíz real: applyCoupon() asume que el cupón termina en dos dígitos
> y hace takeLast(2).toInt(). Con "SUMMER" toma "ER" y revienta.

---

## Crash #4 — ArithmeticException (cuotas en cero)

```
Fatal Exception: java.lang.ArithmeticException: / by zero
       at com.example.shopdemo.checkout.CheckoutService.splitIntoInstallments(CheckoutService.kt:37)
       at com.example.shopdemo.MainActivity.onInstallmentsClicked(MainActivity.kt:52)
       at com.example.shopdemo.MainActivity.onCreate$lambda$3(MainActivity.kt:28)
       at android.view.View.performClick(View.java:7659)
       at android.os.Handler.handleCallback(Handler.java:938)
       at android.os.Looper.loop(Looper.java:223)
       at android.app.ActivityThread.main(ActivityThread.java:7656)
```
Custom keys: screen = checkout

> Causa raíz real: splitIntoInstallments() divide el total por months sin
> validar que sea > 0. MainActivity pasa 0.
```
