package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i6m implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ s6m d;

    public /* synthetic */ i6m(add addVar, s6m s6mVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = s6mVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r2.emit(r9, r0) == r11) goto L26;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            byte r0 = r9.b
            s6m r1 = r9.d
            add r2 = r9.c
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 1
            r6 = 0
            switch(r0) {
                case 0: goto L6c;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r11 instanceof defpackage.k6m
            if (r0 == 0) goto L20
            r0 = r11
            k6m r0 = (defpackage.k6m) r0
            int r7 = r0.i
            r8 = r7 & r4
            if (r8 == 0) goto L20
            int r7 = r7 - r4
            r0.i = r7
            goto L25
        L20:
            k6m r0 = new k6m
            r0.<init>(r9, r11)
        L25:
            java.lang.Object r9 = r0.h
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r0.i
            r7 = 2
            if (r4 == 0) goto L40
            if (r4 == r5) goto L3a
            if (r4 != r7) goto L36
            defpackage.hzg.W(r9)
            goto L69
        L36:
            defpackage.k530.f(r3)
            goto L6b
        L3a:
            add r2 = r0.j
            defpackage.hzg.W(r9)
            goto L5d
        L40:
            defpackage.hzg.W(r9)
            ab9 r10 = (defpackage.ab9) r10
            com.qazaqtour.qazaqtour.ui.navigator.a r9 = r1.e
            r30 r9 = r9.N6()
            if (r9 == 0) goto L50
            long r3 = r9.a
            goto L52
        L50:
            r3 = 0
        L52:
            r0.j = r2
            r0.i = r5
            java.lang.Object r9 = r1.k(r10, r3, r0)
            if (r9 != r11) goto L5d
            goto L67
        L5d:
            r0.j = r6
            r0.i = r7
            java.lang.Object r9 = r2.emit(r9, r0)
            if (r9 != r11) goto L69
        L67:
            r6 = r11
            goto L6b
        L69:
            kotlin.Unit r6 = kotlin.Unit.a
        L6b:
            return r6
        L6c:
            boolean r0 = r11 instanceof defpackage.h6m
            if (r0 == 0) goto L7d
            r0 = r11
            h6m r0 = (defpackage.h6m) r0
            int r7 = r0.i
            r8 = r7 & r4
            if (r8 == 0) goto L7d
            int r7 = r7 - r4
            r0.i = r7
            goto L82
        L7d:
            h6m r0 = new h6m
            r0.<init>(r9, r11)
        L82:
            java.lang.Object r9 = r0.h
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r0.i
            if (r4 == 0) goto L94
            if (r4 != r5) goto L90
            defpackage.hzg.W(r9)
            goto Laf
        L90:
            defpackage.k530.f(r3)
            goto Lb1
        L94:
            defpackage.hzg.W(r9)
            kotlin.Unit r10 = (kotlin.Unit) r10
            aum r9 = r1.f
            eb9 r9 = r9.q
            g1s r9 = r9.e
            c6x r9 = r9.b
            java.lang.Object r9 = r9.getValue()
            r0.i = r5
            java.lang.Object r9 = r2.emit(r9, r0)
            if (r9 != r11) goto Laf
            r6 = r11
            goto Lb1
        Laf:
            kotlin.Unit r6 = kotlin.Unit.a
        Lb1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6m.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
