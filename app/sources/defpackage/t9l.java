package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.alltrails.alltrails.R;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import io.ktor.http.LinkHeader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t9l implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ t9l(byte b) {
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                np10 np10Var = (np10) obj;
                np10Var.getClass();
                return np10.a(np10Var, null, false, 62);
            case 1:
                np10 np10Var2 = (np10) obj;
                np10Var2.getClass();
                return np10.a(np10Var2, null, true, 61);
            case 2:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                return u.q(new StringBuilder("  "), ((d0r) entry.getKey()).a, " = ", value instanceof byte[] ? w52.F((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
            case 3:
                e56 e56Var = (e56) obj;
                e56Var.getClass();
                g26 pageInfo = e56Var.getPageInfo();
                return Boolean.valueOf((pageInfo != null ? Integer.valueOf(pageInfo.getItemCount()) : null) != null);
            case 4:
                e56 e56Var2 = (e56) obj;
                e56Var2.getClass();
                g26 pageInfo2 = e56Var2.getPageInfo();
                Integer numValueOf = pageInfo2 != null ? Integer.valueOf(pageInfo2.getItemCount()) : null;
                numValueOf.getClass();
                return numValueOf;
            case 5:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.i("MutualConnectionsCachedWorker", "Problem retrieving mutual connections count", th);
                return 0;
            case 6:
                MapCollectionResponse mapCollectionResponse = (MapCollectionResponse) obj;
                mapCollectionResponse.getClass();
                List<b40> maps = mapCollectionResponse.getMaps();
                maps.getClass();
                List<b40> list = maps;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (b40 b40Var : list) {
                    b40Var.getClass();
                    arrayList.add(new pg6(b40Var));
                }
                return arrayList;
            case 7:
                hw6 hw6Var = (hw6) obj;
                hw6Var.getClass();
                return new oml(uq50.z(hw6Var));
            case 8:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.c = true;
                return Unit.a;
            case 9:
                enl enlVar = (enl) obj;
                enlVar.getClass();
                unl unlVar = enlVar.d;
                if (unlVar == null || unlVar.h.u() != enlVar.c.f()) {
                    return null;
                }
                return enlVar.d;
            case 10:
                enl enlVar2 = (enl) obj;
                enlVar2.getClass();
                unl unlVar2 = enlVar2.d;
                if (unlVar2 == null || unlVar2.h.u() != enlVar2.c.f()) {
                    return null;
                }
                return enlVar2.d;
            case 11:
                enl enlVar3 = (enl) obj;
                enlVar3.getClass();
                return Integer.valueOf(enlVar3.c.f());
            case 12:
                ((hw6) obj).getClass();
                return new wml();
            case 13:
                return new bd1((nuu) obj);
            case 14:
                return new ei6(bpa.f(uq50.o0(700, 0, null, 6), 2), bpa.g(uq50.o0(700, 0, null, 6), 2));
            case 15:
                return new ei6(bpa.f(uq50.o0(700, 0, null, 6), 2), bpa.g(uq50.o0(700, 0, null, 6), 2));
            case 16:
                return Unit.a;
            case 17:
                enl enlVar4 = (enl) obj;
                enlVar4.getClass();
                if (!(enlVar4 instanceof unl)) {
                    return null;
                }
                zez zezVar = ((unl) enlVar4).h;
                return zezVar.j(zezVar.u());
            case 18:
                return bpa.f(uq50.o0(700, 0, null, 6), 2);
            case 19:
                enl enlVar5 = ((nml) ((qc1) obj).a()).c;
                enlVar5.getClass();
                int i = enl.g;
                for (enl enlVar6 : j740.D((pj5) enlVar5)) {
                }
                return null;
            case 20:
                return bpa.g(uq50.o0(700, 0, null, 6), 2);
            case 21:
                return bpa.f(uq50.o0(700, 0, null, 6), 2);
            case 22:
                return bpa.g(uq50.o0(700, 0, null, 6), 2);
            case 23:
                return ((nml) obj).g;
            case 24:
                rn4 rn4Var = (rn4) obj;
                rn4.a(rn4Var, LinkHeader.Parameters.Type, gdx.b);
                rn4.a(rn4Var, "value", ut3.U("Any", new emv[0]));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                View view = (View) obj;
                view.getClass();
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                View view2 = (View) obj;
                view2.getClass();
                Object tag = view2.getTag(R.id.nav_controller_view_tag);
                if (tag instanceof WeakReference) {
                    return (dol) ((WeakReference) tag).get();
                }
                if (tag instanceof dol) {
                    return (dol) tag;
                }
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Long.valueOf(((b40) obj).getRemoteId());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                qtg qtgVar = (qtg) obj;
                qtgVar.getClass();
                bp2 bp2Var = ((zs5) qtgVar.a).j;
                xp30 xp30Var = bp2Var.a;
                mys mysVar = bp2Var.b;
                Boolean boolB = xp30Var.B(mysVar != null ? mysVar.w : null);
                return Boolean.valueOf(boolB != null ? boolB.booleanValue() : true);
            default:
                ool oolVar2 = (ool) obj;
                oolVar2.getClass();
                oolVar2.b = true;
                return Unit.a;
        }
    }
}
