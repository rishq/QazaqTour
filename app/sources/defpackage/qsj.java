package defpackage;

import com.mapbox.maps.Style;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qsj implements Style.OnStyleLoaded {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qsj(Object obj, Object obj2, Object obj3, uhl uhlVar, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = uhlVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0021 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v4 java.lang.Object, still in use, count: 2, list:
          (r7v4 java.lang.Object) from 0x004a: PHI (r7 I:??) = (r7v1 java.lang.Object), (r7v4 java.lang.Object) binds: [B:13:0x0049, B:39:0x004a] A[DONT_GENERATE, DONT_INLINE]
          (r7v4 java.lang.Object) from 0x003c: CHECK_CAST (uex) (r7v4 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(com.mapbox.maps.Style r11) {
        /*
            r10 = this;
            byte r0 = r10.b
            uhl r1 = r10.c
            java.lang.Object r2 = r10.f
            java.lang.Object r3 = r10.e
            java.lang.Object r10 = r10.d
            switch(r0) {
                case 0: goto L7c;
                default: goto Ld;
            }
        Ld:
            tfg r10 = (defpackage.tfg) r10
            java.util.List r0 = r10.b
            xje r3 = (defpackage.xje) r3
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r1.getValue()
            tfg r4 = (defpackage.tfg) r4
            java.util.List r4 = r4.b
            java.util.Iterator r4 = r4.iterator()
        L21:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L54
            java.lang.Object r5 = r4.next()
            uex r5 = (defpackage.uex) r5
            java.util.Iterator r6 = r0.iterator()
        L31:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L49
            java.lang.Object r7 = r6.next()
            r8 = r7
            uex r8 = (defpackage.uex) r8
            java.lang.String r8 = r8.a
            java.lang.String r9 = r5.a
            boolean r8 = kotlin.jvm.internal.Intrinsics.f(r8, r9)
            if (r8 == 0) goto L31
            goto L4a
        L49:
            r7 = 0
        L4a:
            uex r7 = (defpackage.uex) r7
            if (r7 != 0) goto L21
            java.lang.String r5 = r5.a
            r11.removeStyleImage(r5)
            goto L21
        L54:
            java.util.Iterator r0 = r0.iterator()
        L58:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L6c
            java.lang.Object r4 = r0.next()
            uex r4 = (defpackage.uex) r4
            java.lang.String r5 = r4.a
            com.mapbox.maps.Image r4 = r4.b
            r11.addImage(r5, r4)
            goto L58
        L6c:
            lje r11 = new lje
            hfj r0 = defpackage.gfj.m0(r2)
            r11.<init>(r0)
            r3.j(r11)
            r1.setValue(r10)
            return
        L7c:
            zks r10 = (defpackage.zks) r10
            els r3 = (defpackage.els) r3
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11.getClass()
            boolean r10 = r10.b
            if (r10 == 0) goto Lbe
            java.lang.Object r10 = r3.b
            if (r11 == r10) goto Lbe
            java.util.List r10 = r11.getStyleLayers()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r0 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.jz4.q(r4, r10)
            r0.<init>(r4)
            java.util.Iterator r10 = r10.iterator()
        La2:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto Lb6
            java.lang.Object r4 = r10.next()
            com.mapbox.maps.StyleObjectInfo r4 = (com.mapbox.maps.StyleObjectInfo) r4
            java.lang.String r4 = r4.getId()
            r0.add(r4)
            goto La2
        Lb6:
            r1.setValue(r0)
            r3.b = r11
            r2.invoke(r11)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsj.onStyleLoaded(com.mapbox.maps.Style):void");
    }
}
