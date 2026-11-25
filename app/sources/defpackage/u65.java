package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u65 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CommunityFeedPagesFragment c;

    public /* synthetic */ u65(CommunityFeedPagesFragment communityFeedPagesFragment, int i) {
        this.b = (byte) 2;
        this.c = communityFeedPagesFragment;
    }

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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        CommunityFeedPagesFragment communityFeedPagesFragment = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                s2l s2lVar = CommunityFeedPagesFragment.B;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-424465461, wceVar, new u65(communityFeedPagesFragment, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                s2l s2lVar2 = CommunityFeedPagesFragment.B;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    q5z q5zVar = (q5z) communityFeedPagesFragment.A.getValue();
                    gh5 gh5Var = fos.a;
                    int i = q5z.q;
                    c4z.b(q5zVar, null, 0.0f, 0.0f, null, gh5Var, wceVar2, 196616, 30);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                s2l s2lVar3 = CommunityFeedPagesFragment.B;
                communityFeedPagesFragment.a0((rk5) obj, p45.i0(1));
                break;
            case 3:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                s2l s2lVar4 = CommunityFeedPagesFragment.B;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    CommunityFeedPagesFragment communityFeedPagesFragment2 = this.c;
                    b39.a(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1701588907, wceVar3, new oa((Object) communityFeedPagesFragment2, (Object) ut3.d0(communityFeedPagesFragment2.x, wceVar3, 0), (Object) hvo.u(communityFeedPagesFragment2.c0().o, wceVar3, 0), (Object) ut3.d0(communityFeedPagesFragment2.c0().n, wceVar3, 0), (byte) 14)), wceVar3, 3072, 6);
                } else {
                    wceVar3.w0();
                }
                break;
            case 4:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                s2l s2lVar5 = CommunityFeedPagesFragment.B;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b39.b(sao.z((Context) wceVar4.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(321391801, wceVar4, new v65(hvo.u(communityFeedPagesFragment.c0().v, wceVar4, 0), communityFeedPagesFragment)), wceVar4, 3072, 6);
                } else {
                    wceVar4.w0();
                }
                break;
            default:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                s2l s2lVar6 = CommunityFeedPagesFragment.B;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    communityFeedPagesFragment.a0(wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ u65(CommunityFeedPagesFragment communityFeedPagesFragment, byte b) {
        this.b = b;
        this.c = communityFeedPagesFragment;
    }
}
