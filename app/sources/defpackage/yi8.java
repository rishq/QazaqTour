package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yi8 {
    public static final List a = iz4.j("en", "es", "fr", "de", "en-gb", "es-mx", "nl-nl", "pt-br", "it-it", "sv-se", "nb-no", "da-dk", "pl-pl", "pt-pt", "en-us", "es-es", "fr-fr", "de-de");
    public static final List b = iz4.j("trail", "ruta", "randonnee", xwt.TYPE, "trail", "ruta", "wandelpad", "sentiero", "led", "sti", "rute", "szlak", "trilho", "trilha");
    public static final List c = iz4.j("parks", "parques", "parcs", "parken", "parchi", "parker", "parki");

    public static final String a(els elsVar) {
        String str = (String) CollectionsKt.firstOrNull((List) elsVar.b);
        elsVar.b = CollectionsKt.Q(1, (Iterable) elsVar.b);
        return str;
    }
}
