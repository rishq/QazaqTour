package defpackage;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class muv extends luv {
    public static HashSet c(Object... objArr) {
        HashSet hashSet = new HashSet(rjk.a(objArr.length));
        w52.S(objArr, hashSet);
        return hashSet;
    }

    public static Set d(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(rjk.a(objArr.length));
        w52.S(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
