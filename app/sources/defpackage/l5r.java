package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum l5r {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    public static final k5r Companion;
    public static final Set<l5r> NUMBER_TYPES;
    public final ckl b;
    public final ckl c;
    public final xvh d;
    public final xvh e;

    static {
        l5r l5rVar = CHAR;
        l5r l5rVar2 = BYTE;
        l5r l5rVar3 = SHORT;
        l5r l5rVar4 = INT;
        l5r l5rVar5 = FLOAT;
        l5r l5rVar6 = LONG;
        l5r l5rVar7 = DOUBLE;
        Companion = new k5r();
        NUMBER_TYPES = w52.a0(new l5r[]{l5rVar, l5rVar2, l5rVar3, l5rVar4, l5rVar5, l5rVar6, l5rVar7});
    }

    l5r(String str) {
        this.b = ckl.e(str);
        this.c = ckl.e(str.concat("Array"));
        f2i f2iVar = f2i.PUBLICATION;
        this.d = myh.a(f2iVar, new j5r(this, (byte) 0));
        this.e = myh.a(f2iVar, new j5r(this, (byte) 1));
    }

    public final evd getArrayTypeFqName() {
        return (evd) this.e.getValue();
    }

    public final ckl getArrayTypeName() {
        return this.c;
    }

    public final evd getTypeFqName() {
        return (evd) this.d.getValue();
    }

    public final ckl getTypeName() {
        return this.b;
    }
}
