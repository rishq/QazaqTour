package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fd6 extends lwx implements Function2 {
    public kzi h;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;
    public final /* synthetic */ tb60 n;
    public final /* synthetic */ Fragment o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd6(long j, boolean z, long j2, long j3, tb60 tb60Var, Fragment fragment, Continuation continuation) {
        super(2, continuation);
        this.j = j;
        this.k = z;
        this.l = j2;
        this.m = j3;
        this.n = tb60Var;
        this.o = fragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new fd6(this.j, this.k, this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((fd6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        kzi kziVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        tb60 tb60Var = this.n;
        if (!z) {
            hzg.W(obj);
            kzi kziVar2 = new kzi(this.j, this.k, this.l, this.m, 48);
            ki8 ki8Var = (ki8) tb60Var.c;
            this.h = kziVar2;
            this.i = true;
            obj = ki8Var.a(this);
            if (obj == vo6Var) {
                return vo6Var;
            }
            kziVar = kziVar2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kziVar = this.h;
            hzg.W(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Fragment fragment = this.o;
        if (zBooleanValue) {
            q qVarRequireActivity = fragment.requireActivity();
            int i = UserContentListActivity.Q;
            Context contextRequireContext = fragment.requireContext();
            contextRequireContext.getClass();
            qVarRequireActivity.startActivity(b3j.A(contextRequireContext, (u8h) tb60Var.d, kziVar));
        } else {
            y supportFragmentManager = fragment.requireActivity().getSupportFragmentManager();
            supportFragmentManager.getClass();
            if (supportFragmentManager.F("ContentListFragment") == null) {
                a aVar = new a(supportFragmentManager);
                aVar.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                aVar.d("ContentListFragment");
                pw5 pw5Var = ContentListFragment.i1;
                Context contextRequireContext2 = fragment.requireContext();
                contextRequireContext2.getClass();
                pw5Var.getClass();
                kziVar.getClass();
                Bundle bundleX = ut3.X(new Pair("arg:title", pw5.o(contextRequireContext2, kziVar)), new Pair("arg:config", kziVar));
                ContentListFragment contentListFragment = new ContentListFragment();
                contentListFragment.setArguments(bundleX);
                aVar.n(R.id.full_screen_layout, contentListFragment, "ContentListFragment");
                aVar.g();
            }
        }
        return Unit.a;
    }
}
