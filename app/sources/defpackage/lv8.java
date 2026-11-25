package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lv8 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ long i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lv8(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.i = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new lv8((mv8) obj2, this.i, continuation, (byte) 0);
            case 1:
                return new lv8((Context) obj2, this.i, continuation, (byte) 1);
            case 2:
                return new lv8((ijc) obj2, this.i, continuation, (byte) 2);
            case 3:
                return new lv8((xme) obj2, this.i, continuation, (byte) 3);
            case 4:
                return new lv8((tki) obj2, this.i, continuation, (byte) 4);
            case 5:
                return new lv8((jpi) obj2, this.i, continuation, (byte) 5);
            case 6:
                return new lv8((sfk) obj2, this.i, continuation, (byte) 6);
            case 7:
                return new lv8((q) obj2, this.i, continuation, (byte) 7);
            case 8:
                return new lv8((htn) obj2, this.i, continuation, (byte) 8);
            case 9:
                return new lv8((xcp) obj2, this.i, continuation, (byte) 9);
            case 10:
                return new lv8((ProfileActivity) obj2, this.i, continuation, (byte) 10);
            case 11:
                return new lv8((ov9) obj2, this.i, continuation, (byte) 11);
            case 12:
                return new lv8((uku) obj2, this.i, continuation, (byte) 12);
            case 13:
                return new lv8((mnu) obj2, this.i, continuation, HttpConstants.CR);
            case 14:
                return new lv8((o120) obj2, this.i, continuation, (byte) 14);
            default:
                return new lv8((z420) obj2, this.i, continuation, (byte) 15);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
        }
        return ((lv8) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:181:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x03cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x0135  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v35 java.lang.Object, still in use, count: 2, list:
          (r1v35 java.lang.Object) from 0x0101: PHI (r1 I:??) = (r1v31 java.lang.Object), (r1v35 java.lang.Object) binds: [B:41:0x0100, B:178:0x0101] A[DONT_GENERATE, DONT_INLINE]
          (r1v35 java.lang.Object) from 0x00f5: CHECK_CAST (l22) (r1v35 java.lang.Object)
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
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
