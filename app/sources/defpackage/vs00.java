package defpackage;

import com.braze.enums.inappmessage.DismissType;
import com.braze.models.inappmessage.InAppMessageHtmlFull;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vs00 {
    public static void a() {
        InAppMessageHtmlFull inAppMessageHtmlFull = new InAppMessageHtmlFull();
        inAppMessageHtmlFull.setMessage("<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n\t<meta charset=\"utf-8\" />\n\t<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n\n\t<title></title>\n\n\t<link rel=\"shortcut icon\" type=\"image/x-icon\" href=\"css/images/favicon.ico\" />\n\n\t<link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\n\t<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\n\t<link href=\"https://fonts.googleapis.com/css2?family=Manrope:wght@500;700&display=swap\" rel=\"stylesheet\">\n\n\t<link rel=\"stylesheet\" href=\"style.css\" />\n</head>\n<body>\n\t<div class=\"wrapper\">\n\t\t<div class=\"modal-full modal-full--alt \">\n\t\t\t<div class=\"modal__inner\">\n\t\t\t\t<button type=\"button\" class=\"btn-circle modal__btn-close\">\n\t\t\t\t\t<i>\n\t\t\t\t\t\t<a href=\"appboy://close\">\n\t\t\t\t\t\t<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"17\" fill=\"none\">\n\t\t\t\t\t\t\t<path fill=\"currentColor\" fill-rule=\"evenodd\" d=\"M3.864 3.428a.75.75 0 1 0-1.06 1.06l4.135 4.137-4.136 4.136a.75.75 0 0 0 1.06 1.061L8 9.686l4.136 4.136a.75.75 0 0 0 1.061-1.06L9.061 8.625l4.136-4.136a.75.75 0 1 0-1.06-1.06L8 7.563 3.864 3.428z\" clip-rule=\"evenodd\"/>\n\t\t\t\t\t\t</svg>\n\t\t\t\t\t\t</a>\t</i>\t\n\t\t\t\t</button>\n\n\t\t\t  <div class=\"modal__content\"> </div><!-- /.modal__content -->\n\n\t\t\t\t<div class=\"modal__actions\">\n\n\t\t\t\t\t<a href=\"alltrails://screen/pro?campaign_id=optimizeUpsellsTest&subhead=%7Bintroductory_price%7D%20for%201%20year,%20then%20only%20%7Bregular_price%7D/year.&button1_line1=Save%20%7Bpromo_percentage%7D%25%20now&sheet_header=Get%20the%20best%20deal%20of%20the%20year&sheet_subhead=%7Bintroductory_price%7D%20for%201%20year,%20then%20only%20%7Bregular_price%7D/year.&sheet_button=Save%20%7Bpromo_percentage%7D%25%20now&sheet_sku_android=alltrails_pro_29_99_initial_14_99_int&sheet_sku_ios=com.alltrails.AllTrails.pro.yearly.30.15&button1_sku_ios=com.alltrails.AllTrails.pro.yearly.30.15.int&button1_sku_android=alltrails_pro_29_99_initial_14_99_int&h=5bdaa9ac6b89a20d209bff3f8e657623\" class=\"modal__btn btn btn--block\">50% off AllTrails+</a>\n\t\t\t\t\n\t\t\t\t</div><!-- /.modal__actions -->\n\t\t\t</div><!-- /.modal__inner -->\n\n\t\t\t<figure class=\"modal__background\">\n\t\t\t\t<img src=\"https://cdn-app-marketing.alltrails.com/iam/NEW_EN-US-IAM-Indy24-App.jpg\" alt=\"\">\n\t\t\t</figure><!-- /.modal__background -->\n\t\t</div><!-- /.modal-full -->\n\t</div><!-- /.wrapper -->\n</body>\n</html>");
        inAppMessageHtmlFull.setAssetsZipRemoteUrl("https://braze-images.com/zip_uploads/files/669eb6644dbbfe0059b2233b/18f5703f0fff7a5ae57b7813270d22768bde6c9c/original.zip?1721677412");
        inAppMessageHtmlFull.setDismissType(DismissType.MANUAL);
        inAppMessageHtmlFull.setBackgroundColor(0);
        inAppMessageHtmlFull.setMessageTextColor(0);
        inAppMessageHtmlFull.setIconColor(0);
        inAppMessageHtmlFull.setIconBackgroundColor(0);
        Pair pair = new Pair("braze_iam_type", vk3.SeasonalUpsell.getBrazeValue());
        Unit unit = Unit.a;
        inAppMessageHtmlFull.setExtras(sjk.e(pair, new Pair("braze_promo_upsell_deeplink", "alltrails://screen/pro?campaign_id=edgarTest&subhead=%7Bintroductory_price%7D%20for%201%20year,%20then%20only%20%7Bregular_price%7D/year.&button1_line1=Save%20%7Bpromo_percentage%7D%25%20now&sheet_header=Get%20the%20best%20deal%20of%20the%20year&sheet_subhead=%7Bintroductory_price%7D%20for%201%20year,%20then%20only%20%7Bregular_price%7D/year.&sheet_button=Save%20%7Bpromo_percentage%7D%25%20now&sheet_sku_android=alltrails_pro_35_99_initial_17_99_int&sheet_sku_ios=com.alltrails.AllTrails.pro.yearly.30.15.int&button1_sku_ios=com.alltrails.AllTrails.pro.yearly.30.15.int&button1_sku_android=alltrails_pro_35_99_initial_17_99_int&h=60501558071a122aea9084111e090bc6")));
        BrazeInAppMessageManager.INSTANCE.getInstance().addInAppMessage(inAppMessageHtmlFull);
    }
}
