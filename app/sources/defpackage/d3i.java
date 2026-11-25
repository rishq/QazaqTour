package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.b;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.alltrails.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d3i {
    public final /* synthetic */ byte a;
    public final al b;
    public final int c;
    public final Object d;

    public d3i(wvh wvhVar) {
        this.a = (byte) 0;
        wvhVar.getClass();
        this.d = wvhVar;
        this.b = al.Activities;
        this.c = R.string.feed;
    }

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
    public final void a(jk8 jk8Var, o7l o7lVar, rk5 rk5Var, int i) {
        jk8 jk8Var2 = jk8Var;
        byte b = this.a;
        Continuation continuation = null;
        pk5 pk5Var = qk5.a;
        Object obj = this.d;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                o7lVar.getClass();
                wce wceVar = (wce) rk5Var;
                wceVar.H0(-1367520152);
                int i2 = i | (wceVar.h(jk8Var2) ? 4 : 2) | (wceVar.j(this) ? 256 : 128);
                if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
                    Object objO0 = wceVar.o0();
                    Object obj2 = objO0;
                    if (objO0 == pk5Var) {
                        pw5 pw5Var = ContentListFragment.i1;
                        s9 s9Var = (s9) ((wvh) obj).get();
                        s9Var.getClass();
                        ws10 ws10Var = s9Var.a.k;
                        ws10Var.getClass();
                        yyi yyiVar = new yyi(ws10Var.p(), true, false);
                        pw5Var.getClass();
                        Bundle bundleC = pw5.c(yyiVar, null);
                        bundleC.putBoolean("arg:emitCommunityFeedScrollEvents", true);
                        wceVar.R0(bundleC);
                        obj2 = bundleC;
                    }
                    Bundle bundle = (Bundle) obj2;
                    Object objO1 = wceVar.o0();
                    Object obj3 = objO1;
                    if (objO1 == pk5Var) {
                        kqw kqwVarD = b.d(null, vlf.t);
                        wceVar.R0(kqwVarD);
                        obj3 = kqwVarD;
                    }
                    uhl uhlVar = (uhl) obj3;
                    Object objO2 = wceVar.o0();
                    Object obj4 = objO2;
                    if (objO2 == pk5Var) {
                        edc edcVar = new edc(uhlVar, (byte) 9);
                        wceVar.R0(edcVar);
                        obj4 = edcVar;
                    }
                    int i3 = i2 & 14;
                    dl5.p(jk8Var, ContentListFragment.class, bundle, (Function1) obj4, o7lVar, wceVar, ((i3 | 3456) & 14) | 27648);
                    jk8Var2 = jk8Var;
                    ycd ycdVar = jk8Var2.c;
                    b3 = i3 != 4 ? (byte) 0 : (byte) 1;
                    Object objO3 = wceVar.o0();
                    Object obj5 = objO3;
                    if (b3 != 0 || objO3 == pk5Var) {
                        c3i c3iVar = new c3i(jk8Var2, uhlVar, continuation, b2);
                        wceVar.R0(c3iVar);
                        obj5 = c3iVar;
                    }
                    isg.k(wceVar, ycdVar, (Function2) obj5);
                } else {
                    wceVar.w0();
                }
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zfc(this, jk8Var2, o7lVar, i, (byte) 17);
                }
                break;
            case 1:
                Bundle bundle2 = jk8Var2.b;
                o7lVar.getClass();
                wce wceVar2 = (wce) rk5Var;
                wceVar2.H0(424363844);
                int i4 = i | (wceVar2.h(jk8Var2) ? 4 : 2);
                int i5 = (wceVar2.h(this) ? 256 : 128) | i4;
                if (wceVar2.t0(i5 & 1, (i5 & 147) != 146)) {
                    boolean zH = wceVar2.h(bundle2);
                    Object objO4 = wceVar2.o0();
                    if (zH || objO4 == pk5Var) {
                        vs5 vs5Var = PagedCommunityFeedFragment.A;
                        CommunityFeedConfiguration communityFeedConfiguration = (CommunityFeedConfiguration) ((Function1) obj).invoke(bundle2);
                        vs5Var.getClass();
                        communityFeedConfiguration.getClass();
                        objO4 = ut3.X(new Pair("CommunityFeedConfigurationKey", communityFeedConfiguration));
                        wceVar2.R0(objO4);
                    }
                    Bundle bundle3 = (Bundle) objO4;
                    Object objO5 = wceVar2.o0();
                    if (objO5 == pk5Var) {
                        objO5 = b.d(null, vlf.t);
                        wceVar2.R0(objO5);
                    }
                    uhl uhlVar2 = (uhl) objO5;
                    Object objO6 = wceVar2.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new edc(uhlVar2, (byte) 10);
                        wceVar2.R0(objO6);
                    }
                    int i6 = i5 & 14;
                    dl5.p(jk8Var2, PagedCommunityFeedFragment.class, bundle3, (Function1) objO6, o7lVar, wceVar2, ((i6 | 3456) & 14) | 27648);
                    jk8Var2 = jk8Var2;
                    ycd ycdVar2 = jk8Var2.c;
                    b2 = i6 == 4 ? (byte) 1 : (byte) 0;
                    Object objO7 = wceVar2.o0();
                    if (b2 != 0 || objO7 == pk5Var) {
                        objO7 = new c3i(jk8Var2, uhlVar2, continuation, b3);
                        wceVar2.R0(objO7);
                    }
                    isg.k(wceVar2, ycdVar2, (Function2) objO7);
                } else {
                    wceVar2.w0();
                }
                f6s f6sVarE2 = wceVar2.E();
                if (f6sVarE2 != null) {
                    f6sVarE2.d = new zfc(this, jk8Var2, o7lVar, i, (byte) 18);
                }
                break;
            default:
                o7lVar.getClass();
                wce wceVar3 = (wce) rk5Var;
                wceVar3.H0(-502040370);
                int i7 = i | (wceVar3.h(jk8Var2) ? 4 : 2) | (wceVar3.h(this) ? 256 : 128);
                if (wceVar3.t0(i7 & 1, (i7 & 147) != 146)) {
                    egc.x.M(jk8Var, (tnt) obj, o7lVar, null, wceVar3, (i7 & 14) | 25024);
                } else {
                    wceVar3.w0();
                }
                f6s f6sVarE3 = wceVar3.E();
                if (f6sVarE3 != null) {
                    f6sVarE3.d = new zmu((Object) this, (Object) jk8Var, (Object) o7lVar, i, (byte) 21);
                }
                break;
        }
    }

    public final al b() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b;
    }

    public d3i(al alVar, int i, Function1 function1) {
        this.a = (byte) 1;
        alVar.getClass();
        this.b = alVar;
        this.c = i;
        this.d = function1;
    }

    public d3i(tnt tntVar) {
        this.a = (byte) 2;
        this.d = tntVar;
        this.b = al.Overview;
        this.c = R.string.activity_tab_summary_title;
    }
}
