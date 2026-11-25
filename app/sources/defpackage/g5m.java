package defpackage;

import com.mapbox.maps.MapboxMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g5m implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ g5m(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        umo umoVar = umo.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                pzt pztVar = (pzt) obj;
                pztVar.getClass();
                function1.invoke(new d4m(pztVar));
                break;
            case 1:
                ((iy5) obj).getClass();
                function1.invoke(iy5.Garmin);
                break;
            case 2:
                ((iy5) obj).getClass();
                function1.invoke(iy5.Coros);
                break;
            case 3:
                lzt lztVar = (lzt) obj;
                lztVar.getClass();
                function1.invoke(new d4m(lztVar));
                break;
            case 4:
                function1.invoke(new inm(((Integer) obj).intValue()));
                break;
            case 5:
                function1.invoke(new inm(((Integer) obj).intValue()));
                break;
            case 6:
                function1.invoke(new ilm(((Boolean) obj).booleanValue()));
                break;
            case 7:
                int iFloatValue = (int) ((Float) obj).floatValue();
                Integer numValueOf = Integer.valueOf(iFloatValue);
                if (iFloatValue <= 0) {
                    numValueOf = null;
                }
                function1.invoke(new flm(numValueOf != null ? Integer.valueOf(numValueOf.intValue() - 1) : null));
                break;
            case 8:
                function1.invoke(new elm(((Float) obj).floatValue()));
                break;
            case 9:
                function1.invoke(new hlm(((Float) obj).floatValue()));
                break;
            case 10:
                function1.invoke(new zqm(((Boolean) obj).booleanValue()));
                break;
            case 11:
                function1.invoke(new xqm(((Boolean) obj).booleanValue()));
                break;
            case 12:
                function1.invoke(new uqm(((Boolean) obj).booleanValue()));
                break;
            case 13:
                function1.invoke(new vqm((int) ((Float) obj).floatValue()));
                break;
            case 14:
                String str = (String) obj;
                str.getClass();
                function1.invoke(new izm(str));
                break;
            case 15:
                function1.invoke(new mzm(((Boolean) obj).booleanValue()));
                break;
            case 16:
                function1.invoke(new kzm(((Long) obj).longValue()));
                break;
            case 17:
                List list = (List) obj;
                list.getClass();
                function1.invoke(new nzm(list));
                break;
            case 18:
                function1.invoke(new hzm(((Boolean) obj).booleanValue()));
                break;
            case 19:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                function1.invoke(bool);
                break;
            case 20:
                function1.invoke((Long) obj);
                break;
            case 21:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                function1.invoke(bool2);
                break;
            case 22:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                function1.invoke(bool3);
                break;
            case 23:
                function1.invoke((Long) obj);
                break;
            case 24:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                function1.invoke(bool4);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                log logVar = (log) obj;
                logVar.a = MapboxMap.QFE_OFFSET;
                logVar.c.c(function1, MapboxMap.QFE_OFFSET);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Boolean) obj).booleanValue();
                function1.invoke(umoVar);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Boolean) obj).booleanValue();
                function1.invoke(new tmo(null));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Boolean) obj).getClass();
                function1.invoke(new jlo(umoVar));
                break;
            default:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                function1.invoke(Integer.valueOf((int) (guhVar.g() & 4294967295L)));
                break;
        }
        return Unit.a;
    }
}
