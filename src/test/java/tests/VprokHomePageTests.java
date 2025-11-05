package tests;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import data.Categories;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

@DisplayName("Тесты на блоки и содержание главной страницы")
public class VprokHomePageTests {

    @BeforeEach
    void preconditions() {
        open("https://www.vprok.ru/");
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 3000;
    }

    @ValueSource(strings = {
            "Зоотовары", "Детские товары", "Красота и здоровье", "О доставке"
    })
    @ParameterizedTest(name = "В шапке отображается информационный раздел {0}")
    @Tag("WEB")
    void infoBlocksAreVisibleInTheHeader(String infoBlockHeader) {
        $$(".UiSharedNavigationLinksAndMore_list__2keQZ a")
                .filterBy(Condition.text(infoBlockHeader))
                .shouldHave(CollectionCondition.sizeGreaterThan(0));
    }

    @CsvSource({
            "хлеб , Хлеб",
            "молоко 3 процента , Молоко ",
            "ВОДА , Вода"
    })
    @ParameterizedTest(name = "В поисковом запросе {0} отображается карточка товара {1}")
    @Tag("WEB")
    void searchQueryContainsProductCard(String searchQuery, String serchedProductName) {
        $(".UiSharedInputSearch_input__G0Un1").setValue(searchQuery).pressEnter();
        $(".SearchResultsInformer_title__FVcvT").shouldBe(visible);
        $(".UiProductTileMain_root__Zk2eh.UiProductTileMain_listing__t356q")
                .shouldHave(text(serchedProductName));
    }

    @ParameterizedTest(name = "В каталоге присутствует категория {0}")
    @EnumSource(value = Categories.class)
    @Tags({
            @Tag("WEB"),
            @Tag("SMOKE")
    })
    void mainCategoriesInCatalogAreDisplayed(Categories categories) {
        $(".BurgerButton_burger__k87p1").shouldBe(visible).click();
        $(".FeatureCatalogNavigationDesktop_parents__ts8uK").shouldHave(text(categories.categoryName));
    }

}
