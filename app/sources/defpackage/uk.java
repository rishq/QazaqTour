package defpackage;

import com.mapbox.maps.extension.style.types.PromoteId;
import io.ktor.server.engine.ShutDownUrl;
import io.ktor.server.engine.internal.ApplicationUtilsJvmKt;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ uk(i60 i60Var, String str) {
        this.b = (byte) 8;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        Object objValueOf = null;
        boolean z = true;
        z = true;
        String str = this.c;
        switch (b) {
            case 0:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, str);
                return Unit.a;
            case 1:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.g(mivVar2, str);
                return Unit.a;
            case 2:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.g(mivVar3, str);
                return Unit.a;
            case 3:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.g(mivVar4, str);
                return Unit.a;
            case 4:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                jiv.g(mivVar5, str);
                return Unit.a;
            case 5:
                return ApplicationUtilsJvmKt.configureShutdownUrl$lambda$0(str, (ShutDownUrl.Config) obj);
            case 6:
                miv mivVar6 = (miv) obj;
                mivVar6.getClass();
                jiv.g(mivVar6, str);
                return Unit.a;
            case 7:
                ((File) obj).getClass();
                return str;
            case 8:
                File file = (File) obj;
                file.getClass();
                str.getClass();
                return new dfw(new rew(new d43(file, str, (byte) 1), z ? (byte) 1 : (byte) 0), new k8c(new awc((byte) 1), (byte) 8));
            case 9:
                miv mivVar7 = (miv) obj;
                mivVar7.getClass();
                jiv.g(mivVar7, str);
                jiv.k(mivVar7, 0);
                return Unit.a;
            case 10:
                miv mivVar8 = (miv) obj;
                mivVar8.getClass();
                if (str != null) {
                    jiv.g(mivVar8, str);
                }
                return Unit.a;
            case 11:
                ud20 ud20Var = (ud20) obj;
                ud20Var.getClass();
                ((nqw) ud20Var.n).setValue(new cdx(str));
                ((nqw) ud20Var.t).setValue(new fjr(u84.R(new PromoteId("waypoint_id", (String) null))));
                return Unit.a;
            case 12:
                miv mivVar9 = (miv) obj;
                mivVar9.getClass();
                jiv.c(mivVar9, str, new b97((byte) 0));
                return Unit.a;
            case 13:
                miv mivVar10 = (miv) obj;
                mivVar10.getClass();
                jiv.c(mivVar10, str, new b97((byte) 0));
                return Unit.a;
            case 14:
                miv mivVar11 = (miv) obj;
                mivVar11.getClass();
                jiv.g(mivVar11, str);
                return Unit.a;
            case 15:
                miv mivVar12 = (miv) obj;
                mivVar12.getClass();
                jiv.g(mivVar12, str);
                return Unit.a;
            case 16:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_trail_visitations_busy_labels_token WHERE token = ? LIMIT 1");
                try {
                    ufuVarI1.I(1, str);
                    return ufuVarI1.g1() ? new db8(ufuVarI1.getLong(syi.G(ufuVarI1, "_tokenId")), ufuVarI1.Q0(syi.G(ufuVarI1, "token"))) : null;
                } finally {
                    ufuVarI1.close();
                }
            case 17:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT _canonicalTrailId FROM table_trail WHERE slug = ? LIMIT 1");
                try {
                    ufuVarI2.I(1, str);
                    if (ufuVarI2.g1() && !ufuVarI2.isNull(0)) {
                        objValueOf = Long.valueOf(ufuVarI2.getLong(0));
                        break;
                    }
                    return objValueOf;
                } finally {
                    ufuVarI2.close();
                }
            case 18:
                s0k s0kVar = (s0k) obj;
                s0kVar.getClass();
                if (str != null && !Intrinsics.f(s0kVar.g(), str)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 19:
                miv mivVar13 = (miv) obj;
                mivVar13.getClass();
                if (str != null) {
                    jiv.g(mivVar13, str);
                }
                return Unit.a;
            case 20:
                miv mivVar14 = (miv) obj;
                mivVar14.getClass();
                jiv.c(mivVar14, str, new b97((byte) 0));
                return Unit.a;
            case 21:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bihVar.putString("io.embrace.deviceid", str);
                return Unit.a;
            case 22:
                miv mivVar15 = (miv) obj;
                mivVar15.getClass();
                jiv.g(mivVar15, str);
                return Unit.a;
            case 23:
                miv mivVar16 = (miv) obj;
                mivVar16.getClass();
                jiv.k(mivVar16, 6);
                if (str != null) {
                    jiv.g(mivVar16, str);
                }
                return Unit.a;
            case 24:
                bih bihVar2 = (bih) obj;
                bihVar2.getClass();
                bihVar2.putString("io.embrace.lastappversion", str);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                bih bihVar3 = (bih) obj;
                bihVar3.getClass();
                bihVar3.putString("io.embrace.lastosversion", str);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                bih bihVar4 = (bih) obj;
                bihVar4.getClass();
                bihVar4.putString("io.embrace.userid", str);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                bih bihVar5 = (bih) obj;
                bihVar5.getClass();
                bihVar5.putString("io.embrace.username", str);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                bih bihVar6 = (bih) obj;
                bihVar6.getClass();
                bihVar6.putString("io.embrace.useremail", str);
                return Unit.a;
            default:
                miv mivVar17 = (miv) obj;
                mivVar17.getClass();
                jiv.g(mivVar17, str);
                return Unit.a;
        }
    }

    public /* synthetic */ uk(String str, byte b) {
        this.b = b;
        this.c = str;
    }
}
