# Lekce 05 – tabulka životního cyklu

| Scénář | Můj předpoklad | Skutečnost z Logcatu | Proč se to liší |
|---|---|---|---|
| 1. Start aplikace z ikony | onCreate -> onStart -> onResume | onCreate -> onStart -> onResume | - |
| 2. Rotace displeje | onPause -> onStop -> onDestroy(isFinishing = False) -> onCreate(savedInstanceState = Bundle) -> onStart -> onResume | onPause -> onStop -> onDestroy(isFinishing = False) -> onCreate(savedInstanceState = Bundle) -> onStart -> onResume | - |
| 3. Stisk Home | onPause -> onStop | onPause -> onStop | - |
| 4. Návrat do aplikace | onRestart -> onCreate -> onStart -> onResume  | onRestart -> onCreate -> onStart -> onResume | Activity se pří restartu nemusí vytvářet znovu |
| 5. Stisk Zpět na MainActivity | onPause -> onStop | onPause -> onStop | - |
| 6. adb shell am kill na pozadí + návrat | PROCESS ENDED -> onCreate(savedInstanceState = Bundle) -> onStart -> onResume | PROCESS ENDED -> onCreate(savedInstanceState = Bundle) -> onStart -> onResume | - |