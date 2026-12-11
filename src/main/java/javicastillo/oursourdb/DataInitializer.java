package javicastillo.oursourdb;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javicastillo.oursourdb.model.Ingrediente;
import javicastillo.oursourdb.model.Producto;
import javicastillo.oursourdb.model.Receta;
import javicastillo.oursourdb.model.Rol;
import javicastillo.oursourdb.model.Usuario;
import javicastillo.oursourdb.repository.IngredienteRepository;
import javicastillo.oursourdb.repository.ProductoRepository;
import javicastillo.oursourdb.repository.RecetaRepository;
import javicastillo.oursourdb.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Carga los datos iniciales la primera vez (solo si cada tabla está vacía). */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private IngredienteRepository ingredienteRepository;
    @Autowired
    private RecetaRepository recetaRepository;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            usuarioRepository.save(new Usuario("admin@oursour.cl", "admin123", Rol.ADMIN));
            usuarioRepository.save(new Usuario("cliente@oursour.cl", "cliente123", Rol.CLIENTE));
        }

        if (productoRepository.count() == 0) {
            productoRepository.save(new Producto("Mix Sour Limón", 2990, 50, 0xFFF0E250L));
            productoRepository.save(new Producto("Mix Sour Maqui", 2990, 20, 0xFFBF93D9L));
            productoRepository.save(new Producto("Mix Sour Merkén", 2990, 15, 0xFFDA6450L));
        }

        if (ingredienteRepository.count() == 0) {
            String[][] ings = {
                {"Amaretto", "DESTILADOS"},
                {"Pisco", "DESTILADOS"},
                {"Vodka", "DESTILADOS"},
                {"Ron", "DESTILADOS"},
                {"Gin", "DESTILADOS"},
                {"Tequila", "DESTILADOS"},
                {"Bourbon", "DESTILADOS"},
                {"Whisky", "DESTILADOS"},
                {"Fireball Whisky", "DESTILADOS"},
                {"Apple Bourbon", "DESTILADOS"},
                {"Honey Bourbon", "DESTILADOS"},
                {"Vodka Vainilla", "DESTILADOS"},
                {"Ramazzotti Rosato", "DESTILADOS"},
                {"Cointreau", "DESTILADOS"},
                {"Licor de Naranja", "DESTILADOS"},
                {"Licor de Sauco", "DESTILADOS"},
                {"Limón", "FRUTAS Y JUGOS"},
                {"Maqui", "FRUTAS Y JUGOS"},
                {"Naranja", "FRUTAS Y JUGOS"},
                {"Mango", "FRUTAS Y JUGOS"},
                {"Pomelo", "FRUTAS Y JUGOS"},
                {"Berries", "FRUTAS Y JUGOS"},
                {"Frambuesa", "FRUTAS Y JUGOS"},
                {"Mix Sour Limón", "OUR SOUR"},
                {"Mix Sour Merkén", "OUR SOUR"},
                {"Mix Sour Maqui", "OUR SOUR"},
                {"Soda", "MEZCLADORES Y BEBIDAS"},
                {"Agua con gas", "MEZCLADORES Y BEBIDAS"},
                {"Pink Soda", "MEZCLADORES Y BEBIDAS"},
                {"Ginger Ale", "MEZCLADORES Y BEBIDAS"},
                {"Ginger Beer", "MEZCLADORES Y BEBIDAS"},
                {"Agua Tónica", "MEZCLADORES Y BEBIDAS"},
                {"Kombuchacha", "MEZCLADORES Y BEBIDAS"},
                {"Té Elixir Dilmah", "MEZCLADORES Y BEBIDAS"},
                {"Syrup de Alulosa", "ENDULZANTES Y HIERBAS"},
                {"Miel", "ENDULZANTES Y HIERBAS"},
                {"Albahaca", "ENDULZANTES Y HIERBAS"},
                {"Menta", "ENDULZANTES Y HIERBAS"},
                {"Hierbabuena", "ENDULZANTES Y HIERBAS"},
                {"Sal", "CONDIMENTOS Y OTROS"},
                {"Tajín", "CONDIMENTOS Y OTROS"},
                {"Merkén", "CONDIMENTOS Y OTROS"}
            };
            for (String[] i : ings) {
                ingredienteRepository.save(new Ingrediente(i[0], i[1]));
            }
        }

        if (recetaRepository.count() == 0) {
            Producto[] prod = productoRepository.findAll().stream()
                    .sorted(Comparator.comparing(Producto::getId))
                    .toArray(Producto[]::new);
            receta(
                "Amaretto Sour",
                "amaretto disaronno, bourbon, mix sour limón, mix sour merkén, jugo de naranja",
                "60 ml Amaretto Disaronno · 30 ml Bourbon · 60 ml Mix Sour Limón ó Merkén · 30 ml Jugo de Naranja · 4-5 Cubos de Hielo",
                "Disuelve el Mix Sour Limón o Merkén en agua con hielo.|Añade Amaretto, Bourbon y jugo de naranja.|Agita vigorosamente en coctelera con hielo.|Sirve bien frío en vaso corto y decora con rodaja de naranja.",
                0xFFF0E250L, prod, 1, 3);
            receta(
                "Electric Apple",
                "apple bourbon, fireball whisky, mix sour limón, syrup de alulosa",
                "60 ml Apple Bourbon · 30 ml Fireball Whisky · 60 ml Mix Sour Limón · 15 ml Syrup de alulosa (opcional) · 4-5 Cubos de Hielo",
                "Disuelve el Mix Sour Limón previamente en agua.|Agrega el Apple Bourbon, Fireball Whisky y syrup en una coctelera.|Agita intensamente con abundantes cubos de hielo.|Sirve bien frío en un vaso con hielo.",
                0xFFF0E250L, prod, 1);
            receta(
                "Cinnamon Highball",
                "bourbon, fireball whisky, mix sour limón, mix sour merkén, ginger ale, agua tónica, ginger beer",
                "60 ml Bourbon · 30 ml Fireball Whisky · 60 ml Mix Sour Limón ó Merkén · 4-5 Cubos de Hielo · Rellenar con Ginger Ale, agua tónica o Ginger Beer",
                "Mezcla el Bourbon, Fireball y Mix Sour disuelto con hielo.|Revuelve suavemente con una cuchara de bar.|Sirve en un vaso alto y rellena con Ginger Ale o tónica.|Decora con una rama de canela.",
                0xFFF0E250L, prod, 1, 3);
            receta(
                "Vodka Sour Vainilla",
                "vodka vainilla, vodka, honey bourbon, agua, mix sour limón",
                "150 ml Vodka Vainilla · 50 ml Vodka · 50 ml Honey Bourbon · 100 ml Agua · 1 Sachet Mix Sour Limón (25g) · 10 Cubos de Hielo",
                "Disuelve el sachet de Mix Sour Limón en el agua.|Añade Vodka Vainilla, Vodka estándar y Honey Bourbon con hielo.|Agita con fuerza hasta congelar el vaso mezclador.|Sirve colado bien frío y decora a gusto.",
                0xFFF0E250L, prod, 1);
            receta(
                "Tea Sour",
                "destilado sin alcohol, pisco, gin, ron, whisky, tequila, vodka, mix sour limón, mix sour maqui, té elixir dilmah",
                "60 ml Destilado sin alcohol (Pisco, Gin, Ron, Whisky, Tequila, Vodka) · 60 ml Mix Sour Limón ó Maqui · 30 ml Té Elixir Dilmah · 4-5 Cubos de Hielo",
                "Disuelve el Mix Sour Limón o Maqui elegido.|Mezcla con el destilado y el Té Elixir Dilmah en la coctelera.|Agita vigorosamente con hielo picado.|Sirve frío en un vaso corto.",
                0xFFF0E250L, prod, 1, 2);
            receta(
                "Pinkuchacha Sour",
                "gin provincia botánica, pisco disco 0° alcohol, mix sour maqui, kombuchacha frambuesa, pink soda",
                "30–60 ml Gin Provincia Botánica (o Pisco Disco 0°) · 60 ml Mix Sour Maqui · Kombuchacha Frambuesa y pink soda · 4-5 Cubos de Hielo",
                "Mezcla el Gin o Pisco 0° con el Mix Sour Maqui disuelto.|Agita con hielo y vierte en el vaso.|Rellena con Kombuchacha de Frambuesa y Pink Soda.|Revuelve suavemente y decora con berries.",
                0xFFF0E250L, prod, 2);
            receta(
                "Our Gin Sour",
                "gin, mix sour limón, mix sour maqui, mix sour merkén, syrup de alulosa",
                "45–60 ml Gin · 60 ml Mix Sour Limón, Maqui ó Merkén · 15 ml Syrup de alulosa (opcional) · 4-5 Cubos de Hielo",
                "Junta el Gin, syrup y el Mix Sour disuelto elegido en coctelera.|Agita enérgicamente con hielo durante 15 segundos.|Sirve colado en una copa flauta helada.|Decora con un twist o piel de limón.",
                0xFFF0E250L, prod, 1, 2, 3);
            receta(
                "Our Collins",
                "gin, pisco transparente, vodka, ron blanco, mix sour limón, mix sour maqui, mix sour merkén, syrup de alulosa, miel, soda, ginger ale, tónica",
                "60–75 ml Gin (o Pisco, Vodka, Ron) · 60 ml Mix Sour Limón, Maqui ó Merkén · 30 ml Syrup de alulosa o miel diluida · 4-5 Cubos de Hielo · Rellenar con Soda o Ginger Ale",
                "Mezcla el destilado a elección con el Mix Sour y endulzante.|Agita con hielo y sirve en un vaso tubo/alto.|Rellena hasta el borde con soda, Ginger Ale o tónica.|Revuelve suavemente y decora con una rodaja de limón.",
                0xFFF0E250L, prod, 1, 2, 3);
            receta(
                "Our Mule",
                "pisco, vodka, gin, tequila, mix sour limón, ginger beer",
                "60 ml Pisco (o Vodka, Gin, Tequila) · 60 ml Mix Sour Limón · 4-5 Cubos de Hielo · Rellenar con Ginger Beer",
                "Mezcla el Pisco o destilado base con el Mix Sour Limón.|Agita brevemente en coctelera con hielo.|Sirve sobre abundante hielo en una jarra de cobre o vaso corto.|Rellena con Ginger Beer y decora con menta fresca.",
                0xFFF0E250L, prod, 1);
            receta(
                "Pisauco Sour Maqui",
                "pisco, vodka, licor de sauco, agua, mix sour maqui",
                "200 ml Pisco (o Vodka) · 25–50 ml Licor de Sauco · 100 ml Agua · 1 Sachet Mix Sour Maqui (25g) · 10 Cubos de Hielo",
                "Disuelve el sachet de Mix Sour Maqui en el agua.|Integra el Pisco y el Licor de Sauco en la mezcladora.|Agita con bastante hielo hasta generar buena espuma.|Sirve bien frío en vaso corto o copa.",
                0xFFF0E250L, prod, 2);
            receta(
                "Pisco Sour Albahaca",
                "pisco, agua, mix sour limón, albahaca",
                "250 ml Pisco · 100 ml Agua · 1 Sachet Mix Sour Limón (25g) · 10 Hojas de albahaca fresca · 10 Cubos de Hielo",
                "Disuelve el sachet de Mix Sour Limón en el agua.|Añade el Pisco y las hojas de albahaca al vaso mezclador.|Agita fuertemente con hielo para infusionar la albahaca.|Sirve colado en copas frías y decora con una hoja fresca.",
                0xFFF0E250L, prod, 1);
            receta(
                "Italiano Sour",
                "ramazzotti rosato, pisco transparente, agua, mix sour merkén, mix sour limón",
                "200 ml Ramazzotti Rosato · 100 ml Pisco transparente · 200 ml Agua · 1 Sachet Mix Sour Merkén ó Limón (25g) · 12 Cubos de Hielo",
                "Disuelve el sachet de Mix Sour Merkén o Limón en el agua.|Agrega el Ramazzotti Rosato y el Pisco transparente.|Agita en coctelera con hielo promedio durante 20 segundos.|Sirve bien refrescante en vaso o copa ancha.",
                0xFFF0E250L, prod, 1, 3);
            receta(
                "Queltehue Sour",
                "tajín, sal, merkén, tequila blanco, ramazzotti rosato, mix sour merkén, mix sour limón, jugo de pomelo",
                "Escarchar con Tajín o Sal+Merkén · 30 ml Tequila blanco · 30 ml Ramazzotti Rosato · 60 ml Mix Sour Merkén ó Limón · Jugo de pomelo natural · 4-5 Cubos de Hielo",
                "Escarcha el borde de un vaso corto con Tajín o sal con merkén.|Agita Tequila, Ramazzotti y Mix Sour Merkén o Limón disuelto.|Sirve en el vaso preparado con cubos de hielo.|Rellena con jugo de pomelo natural y revuelve despacio.",
                0xFFF0E250L, prod, 1, 3);
            receta(
                "Our Mojito",
                "ron blanco, mix sour limón, mix sour maqui, menta, hierbabuena, soda, agua con gas",
                "60 ml Ron blanco · 60 ml Mix Sour Limón ó Maqui · 6–10 Hojas frescas de menta · Hielo picado · Rellenar con Soda",
                "Macera suavemente la menta con el Mix Sour disuelto en el vaso.|Añade el Ron blanco y llena el vaso con hielo picado.|Revuelve la mezcla de abajo hacia arriba.|Rellena con agua con gas o soda y decora con un brote de menta.",
                0xFFF0E250L, prod, 1, 2);
            receta(
                "Our Daiquiri Maqui",
                "ron blanco, agua, mix sour maqui, syrup berries",
                "220–250 ml Ron blanco · 100 ml Agua · 1 Sachet Mix Sour Maqui (25g) · 15 ml Syrup Berries · 10 Cubos de Hielo",
                "Disuelve el sachet de Mix Sour Maqui en el agua.|Añade el Ron blanco y el syrup de berries junto con los hielos.|Agita en coctelera enérgicamente.|Sirve en copas cocktail bien frías.",
                0xFFF0E250L, prod, 2);
            receta(
                "Our Margarita",
                "tequila, cointreau, licor de naranja, mix sour limón, mix sour merkén, jugo de naranja, sal",
                "60 ml Tequila · 30 ml Cointreau o Licor de Naranja · 60 ml Mix Sour Limón ó Merkén · 15 ml Jugo de Naranja (opcional) · 4-5 Cubos de Hielo",
                "Escarcha el borde del vaso con sal fina.|Vierte Tequila, Cointreau, jugo de naranja y Mix Sour en coctelera.|Agita con bastante hielo hasta enfriar por completo.|Sirve en el vaso escarchado y decora con rodaja de lima o naranja.",
                0xFFF0E250L, prod, 1, 3);
            receta(
                "Spicy Mango Margarita",
                "tequila, agua, mango, mix sour merkén, syrup de alulosa, sal",
                "210–240 ml Tequila · 100 ml Agua · 100–150 g Mango fresco · 1 Sachet Mix Sour Merkén (25g) · 15 ml Syrup de alulosa · 10 Cubos de Hielo",
                "Escarcha el borde del vaso con sal o Tajín.|Licúa o tritura el mango fresco con el sachet de Mix Sour Merkén disuelto.|Agita en coctelera junto al Tequila, syrup y bastante hielo.|Sirve helado y decora con un trozo de mango en el borde.",
                0xFFF0E250L, prod, 3);
            receta(
                "Mexicillin",
                "tequila, whisky, mix sour limón, mix sour merkén, syrup de alulosa, ginger beer",
                "45–60 ml Tequila · 30 ml Whisky · 60 ml Mix Sour Limón ó Merkén · 15 ml Syrup de alulosa · 4-5 Cubos de Hielo · Ginger Beer (opcional)",
                "Mezcla el Tequila, Whisky, syrup y el Mix Sour disuelto con hielo.|Agita con fuerza en la coctelera durante unos segundos.|Sirve colado en un vaso con cubos de hielo frescos.|Completa opcionalmente con un toque de Ginger Beer y decora.",
                0xFFF0E250L, prod, 1, 3);
        }
    }

    /** Crea una receta; "indices" son las posiciones (1, 2, 3) de los productos asociados. */
    private void receta(String nombre, String etiqueta, String ingredientes, String pasos,
                        long colorHex, Producto[] prod, int... indices) {
        Receta r = new Receta();
        r.setNombre(nombre);
        r.setEtiqueta(etiqueta);
        r.setIngredientes(ingredientes);
        r.setPasos(pasos);
        r.setColorHex(colorHex);
        List<Long> ids = new ArrayList<>();
        for (int i : indices) {
            ids.add(prod[i - 1].getId());
        }
        r.setProductoId(ids);
        recetaRepository.save(r);
    }
}