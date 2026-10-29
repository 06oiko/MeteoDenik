| Bylo napsáne                                                      | Jak se jmenuje                                                                                       | Kolik by býlo řádků v Javě |
|-------------------------------------------------------------------|------------------------------------------------------------------------------------------------------|----------------------------|
| data class Zapis                                                  | public final class Zapis                                                                             | 5 -> 107                   |
| object Prevody                                                    | public final class Prevody                                                                           | 4 -> 13                    |
| fun Double.zaokrouhlenoNaDesetiny():                              | public static final double zaokrouhlenoNaDesetiny(double $this$zaokrouhlenoNaDesetiny)               | 1 -> 3                     |
| fun prumer(zapisy: List<Zapis>, vyber: (Zapis) -> Double): Double | public static final double prumer(@NotNull List zapisy, @NotNull Function1 vyber)                    | 2 -> 19                    |
| suspend fun nactiPoZdrzeni(zapisy: List<Zapis>): List<Zapis>      | public static final Object nactiPoZdrzeni(@NotNull List zapisy, @NotNull Continuation $completion)   | 4 -> 49                    |


1. 9 metod v Javě a ani jedné v Kotlinu. Jedna se nejčastějí o get a set metodech.
2. Je výtvořen pro případ, kdy uživatel ne zadá parametr `poznamka` a použije se defaultní hodnota.