package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class kd10 {
    public static final Set a;
    public static final Set b;
    public static final HashMap c;
    public static final HashMap d;
    public static final LinkedHashSet e;

    static {
        jd10[] jd10VarArrValues = jd10.values();
        ArrayList arrayList = new ArrayList(jd10VarArrValues.length);
        for (jd10 jd10Var : jd10VarArrValues) {
            arrayList.add(jd10Var.getTypeName());
        }
        a = CollectionsKt.Q0(arrayList);
        id10[] id10VarArrValues = id10.values();
        ArrayList arrayList2 = new ArrayList(id10VarArrValues.length);
        for (id10 id10Var : id10VarArrValues) {
            arrayList2.add(id10Var.getTypeName());
        }
        b = CollectionsKt.Q0(arrayList2);
        c = new HashMap();
        d = new HashMap();
        sjk.d(new Pair(id10.UBYTEARRAY, ckl.e("ubyteArrayOf")), new Pair(id10.USHORTARRAY, ckl.e("ushortArrayOf")), new Pair(id10.UINTARRAY, ckl.e("uintArrayOf")), new Pair(id10.ULONGARRAY, ckl.e("ulongArrayOf")));
        jd10[] jd10VarArrValues2 = jd10.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (jd10 jd10Var2 : jd10VarArrValues2) {
            linkedHashSet.add(jd10Var2.getArrayClassId().f());
        }
        e = linkedHashSet;
        for (jd10 jd10Var3 : jd10.values()) {
            c.put(jd10Var3.getArrayClassId(), jd10Var3.getClassId());
            d.put(jd10Var3.getClassId(), jd10Var3.getArrayClassId());
        }
    }

    public static jn4 a(jn4 jn4Var) {
        return (jn4) c.get(jn4Var);
    }

    public static boolean b(ckl cklVar) {
        cklVar.getClass();
        return e.contains(cklVar);
    }

    public static final boolean c(vmh vmhVar) {
        do4 do4VarC;
        vmhVar.getClass();
        if (t410.m(vmhVar) || (do4VarC = vmhVar.c0().C()) == null) {
            return false;
        }
        eh8 eh8VarH = do4VarC.h();
        return (eh8VarH instanceof nro) && Intrinsics.f(((oro) ((nro) eh8VarH)).g, k2x.k) && a.contains(do4VarC.getName());
    }
}
