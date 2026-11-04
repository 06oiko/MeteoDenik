| Bylo napsáne                                                      | Jak se jmenuje                                                                                     | Kolik by býlo řádků v Javě |
| ----------------------------------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------------- |
| data class Zapis                                                  | public final class Zapis                                                                           | 5 -> 107                   |
| object Prevody                                                    | public final class Prevody                                                                         | 4 -> 13                    |
| fun Double.zaokrouhlenoNaDesetiny():                              | public static final double zaokrouhlenoNaDesetiny(double $this$zaokrouhlenoNaDesetiny)             | 1 -> 3                     |
| fun prumer(zapisy: List<Zapis>, vyber: (Zapis) -> Double): Double | public static final double prumer(@NotNull List zapisy, @NotNull Function1 vyber)                  | 2 -> 19                    |
| suspend fun nactiPoZdrzeni(zapisy: List<Zapis>): List<Zapis>      | public static final Object nactiPoZdrzeni(@NotNull List zapisy, @NotNull Continuation $completion) | 4 -> 49                    |

1. 11 metod v Javě a ani jedné v Kotlinu. Gettery mají náznak v podobě vlastností val. Zbylé metody nemájí žádný náznak.
2. Je výtvořen pro případ, kdy uživatel ne zadá parametr `poznamka` a použije se defaultní hodnota.
3. Prvním parametrem je `double $this$zaokrouhlenoNaDesetiny`. Funkce je statickou metodou třídy PitvaKt, volání se tedy určí při kompilaci, ne za běhu. Není polymorfní.
4. Má typ Function1. Lambda je na JVM objekt, který implementuje rozhraní s metodou invoke, která se na parametru volá.
5. Funkce má návratový typ `Object` a přidal se parametr `Continuation`. `switch` je stavový automat.
