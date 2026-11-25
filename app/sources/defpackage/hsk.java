package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hsk extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsk(aum aumVar, byte b) {
        super(1, aumVar, aum.class, "receiveMessage", "receiveMessage(Lcom/qazaqtour/navigator/statecontainer/NavigatorMessageHandler$Message;)V", 0);
        this.b = b;
        switch (b) {
            case 14:
                super(1, aumVar, aum.class, "receiveMessage", "receiveMessage(Lcom/qazaqtour/navigator/statecontainer/NavigatorMessageHandler$Message;)V", 0);
                break;
            case 15:
            default:
                break;
            case 16:
                super(1, aumVar, aum.class, "selectActivity", "selectActivity(Ljava/lang/String;)V", 0);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0350  */
    /* JADX WARN: Code duplicated, block: B:183:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:253:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:? A[LOOP:6: B:73:0x0238->B:259:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0145  */
    /* JADX WARN: Code duplicated, block: B:42:0x0148  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01fb A[LOOP:5: B:67:0x01f5->B:69:0x01fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x023e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0254  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v25 java.lang.Object, still in use, count: 2, list:
          (r4v25 java.lang.Object) from 0x0141: PHI (r4 I:??) = (r4v22 java.lang.Object), (r4v25 java.lang.Object) binds: [B:38:0x0140, B:243:0x0141] A[DONT_GENERATE, DONT_INLINE]
          (r4v25 java.lang.Object) from 0x0139: CHECK_CAST (zdv) (r4v25 java.lang.Object)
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
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 1732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hsk.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsk(s6m s6mVar) {
        super(1, s6mVar, t6m.class, "onSavePrivacyLevelForShare", "onSavePrivacyLevelForShare(Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceLevel;)V", 0);
        this.b = (byte) 15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hsk(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
