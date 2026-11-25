package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.maps.Image;
import com.mapbox.maps.ImageContent;
import com.mapbox.maps.Style;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yex {
    public static final Expected a(Style style, uex uexVar) {
        style.getClass();
        uexVar.getClass();
        String str = uexVar.a;
        Float f = uexVar.c;
        return style.addStyleImage(str, f != null ? f.floatValue() : 1.0f, uexVar.b, false, uexVar.d, uexVar.e, uexVar.f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0124, code lost:
    
        if (r0.collect(r7, r1) == r2) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.mapbox.maps.MapView r16, java.lang.String r17, java.util.List r18, defpackage.ofy r19, defpackage.yk6 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yex.b(com.mapbox.maps.MapView, java.lang.String, java.util.List, ofy, yk6):java.lang.Object");
    }

    public static final Map c(uex uexVar) {
        String str;
        Pair pair = new Pair("imageId", uexVar.a);
        Image image = uexVar.b;
        Pair pair2 = new Pair("imageSize", image.getWidth() + "x" + image.getHeight());
        Float f = uexVar.c;
        Pair pair3 = new Pair("scale", Float.valueOf(f != null ? f.floatValue() : 1.0f));
        Pair pair4 = new Pair("stretchX", CollectionsKt.b0(uexVar.d, null, null, null, new o0x((byte) 22), 31));
        Pair pair5 = new Pair("stretchY", CollectionsKt.b0(uexVar.e, null, null, null, new o0x((byte) 23), 31));
        ImageContent imageContent = uexVar.f;
        if (imageContent != null) {
            str = imageContent.getLeft() + "," + imageContent.getTop() + "," + imageContent.getRight() + "," + imageContent.getBottom();
        } else {
            str = "none";
        }
        return sjk.e(pair, pair2, pair3, pair4, pair5, new Pair("content", str));
    }
}
