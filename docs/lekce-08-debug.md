# Cvičení 8.6 — debug

| # | Příznak                                                     | Mechanismus                                                        | Oprava                                                       |
|---|-------------------------------------------------------------|--------------------------------------------------------------------|--------------------------------------------------------------|
| 1 | Otočíte emulátor — počítadlo je 0 (70 ř.)                   | Rotace znovu vytvoří aktivitu i kompozici, a `remember` se ztratí. | `rememberSaveable`                                           |
| 2 | „Vymazat“ smaže seznam bez metody ve ViewModelu (ř. 32, 75) | Veřejný `MutableStateFlow` dovolí UI přepsat stav napřímo.         | privátní `_uiState`, ven `asStateFlow()`, metoda `vymazat()` |
| 3 | Heap dump: u `MainActivity` je víc instancí (ř. 66)         | ViewModel přežije rotaci a drží `LocalContext.current`.            | odstranit `Context` z ViewModelu                             |
| 4 | Pád `... detail/1 cannot be found` (ř. 83)                  | Graf zná jen trasu `detail`, ne `detail/1`.                        | `composable<Detail>` a `navigate(Detail(mesto.id))`          |
