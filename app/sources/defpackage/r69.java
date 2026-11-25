package defpackage;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum r69 {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    public static final Set<r69> ALL;
    public static final Set<r69> ALL_EXCEPT_ANNOTATIONS;
    public static final q69 Companion = new q69();
    public final boolean b;

    static {
        r69[] r69VarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (r69 r69Var : r69VarArrValues) {
            if (r69Var.b) {
                arrayList.add(r69Var);
            }
        }
        ALL_EXCEPT_ANNOTATIONS = CollectionsKt.Q0(arrayList);
        ALL = w52.a0(values());
    }

    r69(boolean z) {
        this.b = z;
    }
}
