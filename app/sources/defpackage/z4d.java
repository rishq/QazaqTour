package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.reviews.FirstPartyReviewsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z4d implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FirstPartyReviewsFragment c;

    public /* synthetic */ z4d(FirstPartyReviewsFragment firstPartyReviewsFragment, byte b) {
        this.b = b;
        this.c = firstPartyReviewsFragment;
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        FirstPartyReviewsFragment firstPartyReviewsFragment = this.c;
        switch (b) {
            case 0:
                wvh wvhVar = firstPartyReviewsFragment.g;
                if (wvhVar != null) {
                    return (z85) wvhVar.get();
                }
                Intrinsics.l("lazyNullStateAnalyticsLogger");
                throw null;
            case 1:
                dgh[] dghVarArr = FirstPartyReviewsFragment.o;
                el20 el20Var = firstPartyReviewsFragment.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 2:
                dgh[] dghVarArr2 = FirstPartyReviewsFragment.o;
                el20 el20Var2 = firstPartyReviewsFragment.f;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                dgh[] dghVarArr3 = FirstPartyReviewsFragment.o;
                l8i viewLifecycleOwner = firstPartyReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Context contextRequireContext = firstPartyReviewsFragment.requireContext();
                contextRequireContext.getClass();
                return new qst(viewLifecycleOwner, contextRequireContext, (z85) firstPartyReviewsFragment.h.getValue(), true, firstPartyReviewsFragment.getResources().getDimension(R.dimen.space_56)).b(new z4d(firstPartyReviewsFragment, (byte) 5));
            case 4:
                dgh[] dghVarArr4 = FirstPartyReviewsFragment.o;
                FirstPartyReviewsFragment firstPartyReviewsFragment2 = this.c;
                g7 g7Var = firstPartyReviewsFragment2.i;
                ((rhv) g7Var.getValue()).B6();
                w7f w7fVar = new w7f();
                firstPartyReviewsFragment2.a0().b.setAdapter(w7fVar);
                firstPartyReviewsFragment2.a0().b.setItemAnimator(null);
                b8v b8vVar = new b8v();
                w7fVar.a(b8vVar);
                mgl mglVar = ((rhv) g7Var.getValue()).j;
                l8i viewLifecycleOwner2 = firstPartyReviewsFragment2.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                vnh vnhVarD0 = ln1.D0(new qin(eo1.p(new qin(ut3.T0(viewLifecycleOwner2, mglVar), new k8c(new awc((byte) 15), (byte) 12), (byte) 0)), new k8c(new oq9((Object) firstPartyReviewsFragment2, (byte) 28), (byte) 10), (byte) 0), "FirstPartyReviewsFragment", null, null, new a5d(b8vVar, (byte) 0), 6);
                l8i viewLifecycleOwner3 = firstPartyReviewsFragment2.getViewLifecycleOwner();
                viewLifecycleOwner3.getClass();
                ut3.l0(vnhVarD0, viewLifecycleOwner3);
                mgl mglVar2 = ((rhv) g7Var.getValue()).j;
                l8i viewLifecycleOwner4 = firstPartyReviewsFragment2.getViewLifecycleOwner();
                viewLifecycleOwner4.getClass();
                vnh vnhVarD1 = ln1.D0(new qin(ut3.T0(viewLifecycleOwner4, mglVar2), new k8c(new awc((byte) 14), (byte) 11), (byte) 0), "FirstPartyReviewsFragment", null, null, new b6a((Object) b8vVar, (Object) firstPartyReviewsFragment2, (byte) 26), 6);
                l8i viewLifecycleOwner5 = firstPartyReviewsFragment2.getViewLifecycleOwner();
                viewLifecycleOwner5.getClass();
                ut3.l0(vnhVarD1, viewLifecycleOwner5);
                l8i viewLifecycleOwner6 = firstPartyReviewsFragment2.getViewLifecycleOwner();
                viewLifecycleOwner6.getClass();
                un8 un8Var = new un8(viewLifecycleOwner6);
                g7 g7Var2 = firstPartyReviewsFragment2.j;
                ged gedVarQ = eo1.q((c6x) ((hnt) g7Var2.getValue()).p.getValue(), 1);
                k7i k7iVar = k7i.STARTED;
                Continuation continuation = null;
                ln1.f0(vbh.B(viewLifecycleOwner6.getLifecycle()), null, null, new a01(un8Var, k7iVar, (ycd) gedVarQ, continuation, (Object) b8vVar, (Object) firstPartyReviewsFragment2, (byte) 15), 3);
                l8i viewLifecycleOwner7 = firstPartyReviewsFragment2.getViewLifecycleOwner();
                ln1.f0(vbh.B(viewLifecycleOwner7.getLifecycle()), null, null, new s36(u.c(viewLifecycleOwner7, viewLifecycleOwner7), k7iVar, (ycd) ((hnt) g7Var2.getValue()).d.e, continuation, (Object) firstPartyReviewsFragment2, (byte) 21), 3);
                ((rhv) g7Var.getValue()).g.b();
                return Unit.a;
            default:
                dgh[] dghVarArr5 = FirstPartyReviewsFragment.o;
                q activity = firstPartyReviewsFragment.getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.w();
                }
                return Unit.a;
        }
    }
}
