package defpackage;

import android.content.Context;
import android.view.View;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.infra.permissions.android.PermissionPrePromptDialog;
import io.ktor.server.http.content.SinglePageApplicationKt;
import io.ktor.server.http.content.StaticContentResolutionKt;
import java.io.File;
import java.net.URL;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dep implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ dep(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(Integer.valueOf((int) (((uug) obj).a & 4294967295L)));
                return Unit.a;
            case 1:
                PermissionPrePromptDialog permissionPrePromptDialog = (PermissionPrePromptDialog) obj;
                permissionPrePromptDialog.getClass();
                permissionPrePromptDialog.s = function1;
                return Unit.a;
            case 2:
                PermissionPrePromptDialog permissionPrePromptDialog2 = (PermissionPrePromptDialog) obj;
                permissionPrePromptDialog2.getClass();
                permissionPrePromptDialog2.s = function1;
                return Unit.a;
            case 3:
                List list = (List) obj;
                list.getClass();
                function1.invoke(CollectionsKt.firstOrNull(list));
                return Unit.a;
            case 4:
                Context context = (Context) obj;
                context.getClass();
                return (View) function1.invoke(context);
            case 5:
                String str = (String) obj;
                str.getClass();
                function1.invoke(str);
                return Unit.a;
            case 6:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                function1.invoke(new uug(guhVar.g()));
                return Unit.a;
            case 7:
                wcg wcgVar = (wcg) obj;
                if (wcgVar instanceof eua) {
                    y.b("PreloadImage", "Problem preloading image", ((eua) wcgVar).c);
                }
                function1.invoke(wcgVar);
                return Unit.a;
            case 8:
                irr irrVar = (irr) obj;
                irrVar.getClass();
                function1.invoke(new grr(irrVar));
                return Unit.a;
            case 9:
                b40 b40Var = (b40) obj;
                cv5 cv5Var = RecordingDetailFragment.P;
                b40Var.getClass();
                function1.invoke(b40Var);
                return Unit.a;
            case 10:
                gss gssVar = (gss) obj;
                gssVar.getClass();
                function1.invoke(gssVar);
                return Unit.a;
            case 11:
                gss gssVar2 = (gss) obj;
                gssVar2.getClass();
                function1.invoke(gssVar2);
                return Unit.a;
            case 12:
                gss gssVar3 = (gss) obj;
                gssVar3.getClass();
                function1.invoke(gssVar3);
                return Unit.a;
            case 13:
                vv3 vv3Var = (vv3) obj;
                vv3Var.getClass();
                function1.invoke(new fss(vv3Var));
                return Unit.a;
            case 14:
                ufu ufuVar = (ufu) obj;
                ufuVar.getClass();
                function1.invoke(new pb3(ufuVar, (byte) 0));
                return Unit.a;
            case 15:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                function1.invoke(Integer.valueOf((int) (guhVar2.g() & 4294967295L)));
                return Unit.a;
            case 16:
                guh guhVar3 = (guh) obj;
                guhVar3.getClass();
                function1.invoke(Integer.valueOf((int) (guhVar3.g() & 4294967295L)));
                return Unit.a;
            case 17:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                function1.invoke(bool);
                return Unit.a;
            case 18:
                and andVar = (and) obj;
                andVar.getClass();
                function1.invoke(Boolean.valueOf(andVar.isFocused()));
                return Unit.a;
            case 19:
                and andVar2 = (and) obj;
                andVar2.getClass();
                function1.invoke(Boolean.valueOf(andVar2.isFocused()));
                return Unit.a;
            case 20:
                and andVar3 = (and) obj;
                andVar3.getClass();
                function1.invoke(Boolean.valueOf(andVar3.isFocused()));
                return Unit.a;
            case 21:
                function1.invoke((fp9) obj);
                return Unit.a;
            case 22:
                ((r8i) obj).getClass();
                function1.invoke(m2w.a);
                return new ql((byte) 5);
            case 23:
                return Boolean.valueOf(SinglePageApplicationKt.singlePageApplication$lambda$6$lambda$5$lambda$4(function1, (File) obj));
            case 24:
                return Boolean.valueOf(SinglePageApplicationKt.singlePageApplication$lambda$3$lambda$2$lambda$1(function1, (URL) obj));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return StaticContentResolutionKt.resolveResource$lambda$1(function1, (URL) obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                guh guhVar4 = (guh) obj;
                guhVar4.getClass();
                function1.invoke(Float.valueOf(szr.j(guhVar4).d));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Boolean) obj).booleanValue();
                function1.invoke(new ilo(rmo.ConditionsGraph));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(new hlo(new emo(((Long) obj).longValue())));
                return Unit.a;
            default:
                uws uwsVar = (uws) obj;
                uwsVar.getClass();
                function1.invoke(new hlo(new fmo(uwsVar.a)));
                return Unit.a;
        }
    }
}
