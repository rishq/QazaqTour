package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fit {
    public static final Regex a = new Regex("\\s+");

    public static final kr0 a(jjt jjtVar) {
        if (Intrinsics.f(jjtVar, cjt.a) || Intrinsics.f(jjtVar, ejt.a)) {
            return kr0.MobileTextReview;
        }
        if (Intrinsics.f(jjtVar, bjt.c) || Intrinsics.f(jjtVar, gjt.a)) {
            return kr0.MobileStarRating;
        }
        if (Intrinsics.f(jjtVar, bjt.a)) {
            return kr0.MobileActivity;
        }
        if (Intrinsics.f(jjtVar, bjt.b)) {
            return kr0.MobileTrailConditions;
        }
        if (Intrinsics.f(jjtVar, fjt.a)) {
            return kr0.MobileAddPhotos;
        }
        if (Intrinsics.f(jjtVar, hjt.a)) {
            return kr0.MobileNameTrip;
        }
        if (jjtVar == null) {
            return kr0.Unknown;
        }
        k530.a();
        return null;
    }

    public static final long b(String str) {
        if (str == null) {
            return 0L;
        }
        List listH = a.h(0, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }
}
