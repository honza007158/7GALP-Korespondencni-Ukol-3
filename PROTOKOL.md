# Protokol: Složení analogových hodin

## Použité zdrojové obrázky

Použil jsem průhledné varianty bez postfixu `B`: `cifernik.png`, `hodinovka.png`, `minutovka.png` a `sekundovka.png`. Jejich alfa kanál umožňuje skládat ručičky přes sebe bez neprůhledných bílých obdélníků. Všechny obrázky mají rozměr 750 × 750 pixelů a společný střed otáčení. Výsledný obrázek se nejprve vyplní bílou barvou, aby odpovídal ukázce zadání.

## Výpočet úhlů

Úhly jsou měřeny po směru hodinových ručiček od 12 hodin. Pro čas `h:m:s` platí:

- sekundová ručička: `s × 6°`,
- minutová ručička: `(m + s / 60) × 6°`,
- hodinová ručička: `((h mod 12) + m / 60 + s / 3600) × 30°`.

Pro čas 08:18:35 vycházejí úhly 210° pro sekundovou, 111,5° pro minutovou a přibližně 249,2917° pro hodinovou ručičku. Minutová ručička se tedy posouvá podle sekund a hodinová podle minut i sekund.

## Rotace a složení obrázku

Každý obrázek ručičky se otáčí pomocí `AffineTransform` kolem středu obrázku `(375, 375)`. Kreslí se na společné plátno ve stejném rozměru jako zdroje. Vrstvy se skládají v pořadí ciferník, hodinová ručička, minutová ručička a sekundová ručička, takže sekundová ručička je navrchu. Výsledek se uloží jako `clock_081835.png` a současně zobrazí v okně Swing.
