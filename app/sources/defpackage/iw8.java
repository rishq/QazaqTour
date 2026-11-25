package defpackage;

import ch.qos.logback.classic.Level;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iw8 {
    public final yza a;
    public final rpv b;
    public final ofy c;
    public final io6 d;
    public final koe e;
    public final qr6 f;
    public final siv g = tiv.a(25);

    public iw8(yza yzaVar, rpv rpvVar, ofy ofyVar, io6 io6Var, koe koeVar, qr6 qr6Var) {
        this.a = yzaVar;
        this.b = rpvVar;
        this.c = ofyVar;
        this.d = io6Var;
        this.e = koeVar;
        this.f = qr6Var;
    }

    public static ArrayList c(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Integer numValueOf = Integer.valueOf(((nhy) obj).b);
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        TreeMap treeMap = new TreeMap(linkedHashMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = treeMap.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            value.getClass();
            oz4.w(arrayList2, a.c(CollectionsKt.B0((Iterable) value, new ms7((byte) 4))));
        }
        return jz4.r(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(nhy nhyVar, yk6 yk6Var) {
        ew8 ew8Var;
        File file;
        byte b;
        Object objA;
        if (yk6Var instanceof ew8) {
            ew8Var = (ew8) yk6Var;
            int i = ew8Var.m;
            if ((i & Level.ALL_INT) != 0) {
                ew8Var.m = i - Level.ALL_INT;
            } else {
                ew8Var = new ew8(this, yk6Var);
            }
        } else {
            ew8Var = new ew8(this, yk6Var);
        }
        Object obj = ew8Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ew8Var.m;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            int i3 = nhyVar.a;
            int i4 = nhyVar.b;
            Serializable serializableB = koe.b(this.e, nhyVar);
            if (gct.b(serializableB) == null) {
                file = new File((String) serializableB);
                if (!file.exists()) {
                    file = null;
                }
            } else {
                file = null;
            }
            b = 12;
            if (file != null) {
                return new dw8(nhyVar, 12, file);
            }
            fw8 fw8Var = new fw8(this, i3, i4, null);
            t36 t36Var = new t36((Object) this, (Object) nhyVar, continuation, (byte) 17);
            ew8Var.h = nhyVar;
            ew8Var.i = this;
            ew8Var.j = (byte) 12;
            ew8Var.m = 1;
            objA = this.a.a(fw8Var, t36Var, ew8Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byte b2 = ew8Var.j;
            iw8 iw8Var = ew8Var.i;
            nhy nhyVar2 = ew8Var.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            b = b2;
            this = iw8Var;
            nhyVar = nhyVar2;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.h(this.c.a(), "ARFinder-DEM--DemTerrainRepositoryImpl", "Problem saving response as PNG file for " + nhyVar, thB, null, null, 24);
            return null;
        }
        File file2 = (File) objA;
        if (file2 != null) {
            return new dw8(nhyVar, b, file2);
        }
        tfj.h(this.c.a(), "ARFinder-DEM--DemTerrainRepositoryImpl", "Problem saving response as PNG file for " + nhyVar, null, null, null, 28);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:55:0x010e, B:57:0x0112, B:60:0x011b, B:62:0x0141, B:61:0x0137, B:42:0x00c1, B:45:0x00d6, B:47:0x00da, B:49:0x00e8, B:52:0x00f1, B:27:0x006e, B:38:0x00a5), top: B:88:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:55:0x010e, B:57:0x0112, B:60:0x011b, B:62:0x0141, B:61:0x0137, B:42:0x00c1, B:45:0x00d6, B:47:0x00da, B:49:0x00e8, B:52:0x00f1, B:27:0x006e, B:38:0x00a5), top: B:88:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x011b A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:55:0x010e, B:57:0x0112, B:60:0x011b, B:62:0x0141, B:61:0x0137, B:42:0x00c1, B:45:0x00d6, B:47:0x00da, B:49:0x00e8, B:52:0x00f1, B:27:0x006e, B:38:0x00a5), top: B:88:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0137 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:55:0x010e, B:57:0x0112, B:60:0x011b, B:62:0x0141, B:61:0x0137, B:42:0x00c1, B:45:0x00d6, B:47:0x00da, B:49:0x00e8, B:52:0x00f1, B:27:0x006e, B:38:0x00a5), top: B:88:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010b, code lost:
    
        if (r0 == r7) goto L54;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r22, defpackage.vie r23, java.util.ArrayList r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw8.b(yk6, vie, java.util.ArrayList):java.lang.Object");
    }
}
