package defpackage;

import android.content.Context;
import com.alltrails.alltrails.ui.user.profile.photo.UserProfilePhotoFragment;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p420 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserProfilePhotoFragment c;

    public /* synthetic */ p420(UserProfilePhotoFragment userProfilePhotoFragment, byte b) {
        this.b = b;
        this.c = userProfilePhotoFragment;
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
        switch (this.b) {
            case 0:
                UserProfilePhotoFragment userProfilePhotoFragment = this.c;
                zn2 zn2Var = userProfilePhotoFragment.j;
                u4u u4uVar = UserProfilePhotoFragment.k;
                l8i viewLifecycleOwner = userProfilePhotoFragment.getViewLifecycleOwner();
                un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
                g7 g7Var = userProfilePhotoFragment.h;
                e1s e1sVar = ((s420) g7Var.getValue()).c.e;
                k7i k7iVar = k7i.STARTED;
                ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new lo00(un8VarC, k7iVar, (ycd) e1sVar, (Continuation) null, (Object) userProfilePhotoFragment, (byte) 5), 3);
                w7f w7fVar = new w7f();
                userProfilePhotoFragment.a0().s.setAdapter(w7fVar);
                userProfilePhotoFragment.c0();
                c8q c8qVar = userProfilePhotoFragment.g;
                if (c8qVar == null) {
                    Intrinsics.l("pagingFactory");
                    throw null;
                }
                q420 q420Var = c8qVar.b;
                Object obj = q420Var.get();
                obj.getClass();
                m7i lifecycle = ((l8i) obj).getLifecycle();
                yuf yufVar = new yuf(c8qVar, HttpConstants.CR);
                wwp wwpVar = new wwp((byte) 8);
                Context contextRequireContext = c8qVar.d.b.requireContext();
                contextRequireContext.getClass();
                l75 l75Var = c8qVar.f;
                Object obj2 = q420Var.get();
                obj2.getClass();
                lyo lyoVar = new lyo(lifecycle, c8q.g, yufVar, wwpVar, contextRequireContext, new skd(vbh.B(((l8i) obj2).getLifecycle()), l75Var.a, l75Var.b, "Photos"), null, null, 448);
                Object obj3 = q420Var.get();
                obj3.getClass();
                oyo oyoVar = new oyo((l8i) obj3, lyoVar, new cn40(15, new v3q((byte) 4)), new wyp(1, c8qVar, c8q.class, "getNullStateItem", "getNullStateItem(Ljava/lang/Throwable;)Lcom/alltrails/infra/legacy/groupie/Group;", 0, (byte) 5), null);
                b8q b8qVar = new b8q(lyoVar, oyoVar);
                w7fVar.a(oyoVar);
                dgh[] dghVarArr = UserProfilePhotoFragment.l;
                dgh dghVar = dghVarArr[1];
                zn2Var.getClass();
                dghVar.getClass();
                zn2Var.d = lyoVar;
                byte b = 5;
                l3j.E(l3j.J(((lyo) zn2Var.getValue(userProfilePhotoFragment, dghVarArr[1])).l.k, new pu10(b))).e(userProfilePhotoFragment.getViewLifecycleOwner(), new ixd(new tc00(userProfilePhotoFragment, (byte) 21), b));
                l8i viewLifecycleOwner2 = userProfilePhotoFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                un8 un8Var = new un8(viewLifecycleOwner2);
                y30 y30Var = z30.Companion;
                String str = userProfilePhotoFragment.b0().d;
                y30Var.getClass();
                mb20 mb20VarA = y30.a(str);
                s420 s420Var = (s420) g7Var.getValue();
                long j = userProfilePhotoFragment.b0().b;
                h9q h9qVar = s420Var.d;
                h9qVar.getClass();
                o0p o0pVar = h9q.b;
                tb2 tb2Var = new tb2(h9qVar, j, mb20VarA, (byte) 2);
                o0pVar.getClass();
                ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new lo00(un8Var, k7iVar, (ycd) nw4.r(new eto(new gb1(tb2Var, null, (byte) 7), o0pVar, null).e, a930.G(s420Var)), (Continuation) null, (Object) b8qVar, (byte) 6), 3);
                return Unit.a;
            default:
                el20 el20Var = this.c.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
