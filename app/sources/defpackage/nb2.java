package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class nb2 {
    public static final lng A;
    public static final lng B;
    public static final lng C;
    public static final lng D;
    public static final lng E;
    public static final /* synthetic */ dgh[] a = {new khl(nb2.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1), new khl(nb2.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1), new khl(nb2.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new khl(nb2.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1), new khl(nb2.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1), new khl(nb2.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/reflect/jvm/internal/impl/km/Modality;", 1), new khl(nb2.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new khl(nb2.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/reflect/jvm/internal/impl/km/ClassKind;", 1), new khl(nb2.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1), new khl(nb2.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1), new khl(nb2.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1), new khl(nb2.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1), new khl(nb2.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1), new khl(nb2.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1), new khl(nb2.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1), new khl(nb2.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new khl(nb2.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1), new khl(nb2.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1), new khl(nb2.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmConstructor;)Lkotlin/reflect/jvm/internal/impl/km/ReturnValueStatus;", 1), new khl(nb2.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/reflect/jvm/internal/impl/km/MemberKind;", 1), new khl(nb2.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new khl(nb2.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/reflect/jvm/internal/impl/km/Modality;", 1), new khl(nb2.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmFunction;)Lkotlin/reflect/jvm/internal/impl/km/ReturnValueStatus;", 1), new khl(nb2.class, "isStatic", "isStatic(Lkotlin/metadata/KmFunction;)Z", 1), new khl(nb2.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new khl(nb2.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/reflect/jvm/internal/impl/km/Modality;", 1), new khl(nb2.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/reflect/jvm/internal/impl/km/MemberKind;", 1), new khl(nb2.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmProperty;)Lkotlin/reflect/jvm/internal/impl/km/ReturnValueStatus;", 1), new khl(nb2.class, "isStatic", "isStatic(Lkotlin/metadata/KmProperty;)Z", 1), new khl(nb2.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new khl(nb2.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/reflect/jvm/internal/impl/km/Modality;", 1), new khl(nb2.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new khl(nb2.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new khl(nb2.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new khl(nb2.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1), new khl(nb2.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1), new khl(nb2.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1), new khl(nb2.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1), new khl(nb2.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new khl(nb2.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1), new khl(nb2.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1), new khl(nb2.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1), new khl(nb2.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1), new khl(nb2.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1)};
    public static final gw7 b;
    public static final gw7 c;
    public static final gw7 d;
    public static final lng e;
    public static final lng f;
    public static final gw7 g;
    public static final gw7 h;
    public static final gw7 i;
    public static final lng j;
    public static final lng k;
    public static final lng l;
    public static final lng m;
    public static final lng n;
    public static final lng o;
    public static final gw7 p;
    public static final gw7 q;
    public static final lng r;
    public static final lng s;
    public static final lng t;
    public static final lng u;
    public static final lng v;
    public static final gw7 w;
    public static final gw7 x;
    public static final lng y;
    public static final lng z;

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
        int i2 = w5d.b;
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
        c6d c6dVar7 = new c6d(j6dVar, 1);
        int i3 = va2.d;
        if (c6dVar7.b != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar7, " was passed"));
            return;
        }
        b = iym.L(cb2.b);
        c = iym.U(lb2.b);
        ya2 ya2Var = ya2.b;
        k6d k6dVar = m6d.f;
        k6dVar.getClass();
        wra entries = kn4.getEntries();
        wra entries2 = kn4.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries2));
        Iterator<E> it = entries2.iterator();
        while (it.hasNext()) {
            arrayList.add(((kn4) it.next()).getFlag$org_jetbrains_kotlin_kotlin_metadata());
        }
        d = new gw7(ya2Var, k6dVar, entries, arrayList);
        j6d j6dVar2 = m6d.g;
        j6dVar2.getClass();
        c6d c6dVar8 = new c6d(j6dVar2, 1);
        v5d v5dVar2 = v5d.b;
        e = new lng(v5dVar2, c6dVar8);
        j6d j6dVar3 = m6d.h;
        j6dVar3.getClass();
        c6d c6dVar9 = new c6d(j6dVar3, 1);
        if (c6dVar9.b != 1 || c6dVar9.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar9, " was passed"));
            return;
        }
        j6d j6dVar4 = m6d.i;
        j6dVar4.getClass();
        c6d c6dVar10 = new c6d(j6dVar4, 1);
        if (c6dVar10.b != 1 || c6dVar10.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar10, " was passed"));
            return;
        }
        j6d j6dVar5 = m6d.j;
        j6dVar5.getClass();
        c6d c6dVar11 = new c6d(j6dVar5, 1);
        if (c6dVar11.b != 1 || c6dVar11.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar11, " was passed"));
            return;
        }
        j6d j6dVar6 = m6d.k;
        j6dVar6.getClass();
        f = new lng(v5dVar2, new c6d(j6dVar6, 1));
        j6d j6dVar7 = m6d.l;
        j6dVar7.getClass();
        c6d c6dVar12 = new c6d(j6dVar7, 1);
        if (c6dVar12.b != 1 || c6dVar12.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar12, " was passed"));
            return;
        }
        j6d j6dVar8 = m6d.m;
        j6dVar8.getClass();
        c6d c6dVar13 = new c6d(j6dVar8, 1);
        if (c6dVar13.b != 1 || c6dVar13.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar13, " was passed"));
            return;
        }
        g = iym.U(mb2.b);
        j6d j6dVar9 = m6d.n;
        j6dVar9.getClass();
        c6d c6dVar14 = new c6d(j6dVar9, 1);
        int i4 = w5d.b;
        if (c6dVar14.b != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar14, " was passed"));
            return;
        }
        j6d j6dVar10 = m6d.o;
        j6dVar10.getClass();
        c6d c6dVar15 = new c6d(j6dVar10, 1);
        if (c6dVar15.b != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar15, " was passed"));
            return;
        }
        fb2 fb2Var = fb2.b;
        k6d k6dVar2 = m6d.p;
        k6dVar2.getClass();
        iym.O(fb2Var, k6dVar2);
        iym.K(za2.b);
        h = iym.U(hb2.b);
        i = iym.L(db2.b);
        j6d j6dVar11 = m6d.r;
        j6dVar11.getClass();
        c6d c6dVar16 = new c6d(j6dVar11, 1);
        x5d x5dVar2 = x5d.b;
        j = new lng(x5dVar2, c6dVar16);
        j6d j6dVar12 = m6d.s;
        j6dVar12.getClass();
        k = new lng(x5dVar2, new c6d(j6dVar12, 1));
        j6d j6dVar13 = m6d.t;
        j6dVar13.getClass();
        l = new lng(x5dVar2, new c6d(j6dVar13, 1));
        j6d j6dVar14 = m6d.u;
        j6dVar14.getClass();
        c6d c6dVar17 = new c6d(j6dVar14, 1);
        if (c6dVar17.b != 1 || c6dVar17.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar17, " was passed"));
            return;
        }
        j6d j6dVar15 = m6d.v;
        j6dVar15.getClass();
        m = new lng(x5dVar2, new c6d(j6dVar15, 1));
        j6d j6dVar16 = m6d.w;
        j6dVar16.getClass();
        n = new lng(x5dVar2, new c6d(j6dVar16, 1));
        j6d j6dVar17 = m6d.x;
        j6dVar17.getClass();
        c6d c6dVar18 = new c6d(j6dVar17, 1);
        if (c6dVar18.b != 1 || c6dVar18.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar18, " was passed"));
            return;
        }
        j6d j6dVar18 = m6d.y;
        j6dVar18.getClass();
        c6d c6dVar19 = new c6d(j6dVar18, 1);
        if (c6dVar19.b != 1 || c6dVar19.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar19, " was passed"));
            return;
        }
        gb2 gb2Var = gb2.b;
        k6d k6dVar3 = m6d.z;
        k6dVar3.getClass();
        iym.O(gb2Var, k6dVar3);
        j6d j6dVar19 = m6d.A;
        j6dVar19.getClass();
        o = new lng(x5dVar2, new c6d(j6dVar19, 1));
        p = iym.U(ib2.b);
        q = iym.L(ab2.b);
        iym.K(xa2.b);
        j6d j6dVar20 = m6d.B;
        j6dVar20.getClass();
        c6d c6dVar20 = new c6d(j6dVar20, 1);
        z5d z5dVar2 = z5d.b;
        r = new lng(z5dVar2, c6dVar20);
        j6d j6dVar21 = m6d.E;
        j6dVar21.getClass();
        s = new lng(z5dVar2, new c6d(j6dVar21, 1));
        j6d j6dVar22 = m6d.F;
        j6dVar22.getClass();
        t = new lng(z5dVar2, new c6d(j6dVar22, 1));
        j6d j6dVar23 = m6d.G;
        j6dVar23.getClass();
        c6d c6dVar21 = new c6d(j6dVar23, 1);
        if (c6dVar21.b != 1 || c6dVar21.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar21, " was passed"));
            return;
        }
        j6d j6dVar24 = m6d.H;
        j6dVar24.getClass();
        c6d c6dVar22 = new c6d(j6dVar24, 1);
        if (c6dVar22.b != 1 || c6dVar22.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar22, " was passed"));
            return;
        }
        j6d j6dVar25 = m6d.I;
        j6dVar25.getClass();
        u = new lng(z5dVar2, new c6d(j6dVar25, 1));
        j6d j6dVar26 = m6d.J;
        j6dVar26.getClass();
        c6d c6dVar23 = new c6d(j6dVar26, 1);
        if (c6dVar23.b != 1 || c6dVar23.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar23, " was passed"));
            return;
        }
        eb2 eb2Var = eb2.b;
        k6d k6dVar4 = m6d.K;
        k6dVar4.getClass();
        iym.O(eb2Var, k6dVar4);
        j6d j6dVar27 = m6d.L;
        j6dVar27.getClass();
        v = new lng(z5dVar2, new c6d(j6dVar27, 1));
        w = iym.U(jb2.b);
        x = iym.L(bb2.b);
        j6d j6dVar28 = m6d.P;
        j6dVar28.getClass();
        c6d c6dVar24 = new c6d(j6dVar28, 1);
        y5d y5dVar2 = y5d.b;
        if (c6dVar24.b != 1 || c6dVar24.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar24, " was passed"));
            return;
        }
        j6d j6dVar29 = m6d.Q;
        j6dVar29.getClass();
        y = new lng(y5dVar2, new c6d(j6dVar29, 1));
        j6d j6dVar30 = m6d.R;
        j6dVar30.getClass();
        z = new lng(y5dVar2, new c6d(j6dVar30, 1));
        c6d c6dVar25 = new c6d(0, 1, 1);
        a6d a6dVar = a6d.b;
        A = new lng(a6dVar, c6dVar25);
        j6d j6dVar31 = m6d.a;
        B = new lng(a6dVar, new c6d(j6dVar31.a + 1, j6dVar31.b, 1));
        j6d j6dVar32 = m6d.b;
        C = new lng(a6dVar, new c6d(j6dVar32.a + 1, j6dVar32.b, 1));
        D = new lng(wa2.b, new c6d(0, 1, 1));
        iym.U(kb2.b);
        j6d j6dVar33 = m6d.M;
        j6dVar33.getClass();
        E = new lng(b6d.b, new c6d(j6dVar33, 1));
        j6d j6dVar34 = m6d.N;
        j6dVar34.getClass();
        c6d c6dVar26 = new c6d(j6dVar34, 1);
        if (c6dVar26.b != 1 || c6dVar26.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar26, " was passed"));
            return;
        }
        j6d j6dVar35 = m6d.O;
        j6dVar35.getClass();
        c6d c6dVar27 = new c6d(j6dVar35, 1);
        if (c6dVar27.b != 1 || c6dVar27.c != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar27, " was passed"));
            return;
        }
        int i5 = va2.d;
        j6d j6dVar36 = m6d.S;
        j6dVar36.getClass();
        c6d c6dVar28 = new c6d(j6dVar36, 1);
        if (c6dVar28.b != 1) {
            wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar28, " was passed"));
            return;
        }
        int i6 = va2.d;
        j6d j6dVar37 = m6d.T;
        j6dVar37.getClass();
        c6d c6dVar29 = new c6d(j6dVar37, 1);
        if (c6dVar29.b == 1) {
            return;
        }
        wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar29, " was passed"));
    }

    public static final kn4 a(xjh xjhVar) {
        return (kn4) d.q(xjhVar, a[9]);
    }

    public static final h6l b(xjh xjhVar) {
        return (h6l) b.q(xjhVar, a[7]);
    }

    public static final ep20 c(lkh lkhVar) {
        lkhVar.getClass();
        return (ep20) p.q(lkhVar, a[34]);
    }

    public static final boolean d(xjh xjhVar) {
        return e.p(xjhVar, a[10]);
    }

    public static final boolean e(xjh xjhVar) {
        return f.p(xjhVar, a[14]);
    }

    public static final boolean f(lkh lkhVar) {
        return r.p(lkhVar, a[37]);
    }
}
