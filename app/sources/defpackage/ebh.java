package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ebh {
    public static final /* synthetic */ dgh[] a = {new khl(ebh.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmClass;)Z", 1), new khl(ebh.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmConstructor;)Z", 1), new khl(ebh.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmFunction;)Z", 1), new khl(ebh.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmProperty;)Z", 1), new khl(ebh.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new khl(ebh.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmValueParameter;)Z", 1), new khl(ebh.class, "isMovedFromInterfaceCompanion", "isMovedFromInterfaceCompanion(Lkotlin/metadata/KmProperty;)Z", 1), new khl(ebh.class, "hasMethodBodiesInInterface", "getHasMethodBodiesInInterface(Lkotlin/metadata/KmClass;)Z", 1), new khl(ebh.class, "isCompiledInCompatibilityMode", "isCompiledInCompatibilityMode(Lkotlin/metadata/KmClass;)Z", 1)};
    public static final lng b;

    static {
        j6d j6dVar = m6d.c;
        j6dVar.getClass();
        c6d c6dVar = new c6d(j6dVar, 1);
        v5d v5dVar = v5d.b;
        if (c6dVar.b != 1 || c6dVar.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar, " was passed"));
            return;
        }
        c6d c6dVar2 = new c6d(j6dVar, 1);
        int i = w5d.b;
        if (c6dVar2.b != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar2, " was passed"));
            return;
        }
        c6d c6dVar3 = new c6d(j6dVar, 1);
        x5d x5dVar = x5d.b;
        if (c6dVar3.b != 1 || c6dVar3.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar3, " was passed"));
            return;
        }
        c6d c6dVar4 = new c6d(j6dVar, 1);
        z5d z5dVar = z5d.b;
        if (c6dVar4.b != 1 || c6dVar4.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar4, " was passed"));
            return;
        }
        c6d c6dVar5 = new c6d(j6dVar, 1);
        y5d y5dVar = y5d.b;
        if (c6dVar5.b != 1 || c6dVar5.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar5, " was passed"));
            return;
        }
        c6d c6dVar6 = new c6d(j6dVar, 1);
        b6d b6dVar = b6d.b;
        if (c6dVar6.b != 1 || c6dVar6.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar6, " was passed"));
            return;
        }
        dbh dbhVar = dbh.b;
        j6d j6dVar2 = cch.a;
        j6dVar2.getClass();
        b = new lng(dbhVar, new c6d(j6dVar2.a, j6dVar2.b, 1));
        int i2 = va2.d;
        j6d j6dVar3 = cch.b;
        j6dVar3.getClass();
        int i3 = j6dVar3.a;
        int i4 = j6dVar3.b;
        c6d c6dVar7 = new c6d(i3, i4, 1);
        if (i4 != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar7, " was passed"));
            return;
        }
        int i5 = va2.d;
        j6d j6dVar4 = cch.c;
        j6dVar4.getClass();
        int i6 = j6dVar4.a;
        int i7 = j6dVar4.b;
        c6d c6dVar8 = new c6d(i6, i7, 1);
        if (i7 == 1) {
            return;
        }
        wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar8, " was passed"));
    }
}
