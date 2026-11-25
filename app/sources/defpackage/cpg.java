package defpackage;

import android.os.Bundle;
import androidx.paging.compose.PagingPlaceholderKey;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.qazaqtour.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuOfflineDialog;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cpg implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ cpg(int i, s0i s0iVar) {
        this.b = (byte) 26;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                prg prgVar = (prg) obj;
                prgVar.getClass();
                String str = prgVar.m;
                irg irgVar = prgVar.p;
                if (str == null || !(irgVar instanceof grg)) {
                    return prgVar;
                }
                grg grgVar = (grg) irgVar;
                return prg.a(prgVar, null, null, null, null, false, false, new erg(new woy(str), grgVar.d ? new brg(grgVar.a) : crg.a, false), null, null, 57343);
            case 2:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 3:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 4:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 5:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 6:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 7:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str2 = (String) entry.getKey();
                k9h k9hVar = (k9h) entry.getValue();
                StringBuilder sb = new StringBuilder();
                fdx.a(str2, sb);
                sb.append(CoreConstants.COLON_CHAR);
                sb.append(k9hVar);
                return sb.toString();
            case 9:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                return Unit.a;
            case 10:
                ((xeh) obj).getClass();
                return Boolean.TRUE;
            case 11:
                ((x8k) obj).getClass();
                return Unit.a;
            case 12:
                return Float.valueOf(((Float) obj).floatValue() / 2.0f);
            case 13:
                z8h z8hVar2 = (z8h) obj;
                z8hVar2.getClass();
                z8hVar2.a = true;
                return Unit.a;
            case 14:
                ((Integer) obj).getClass();
                return Unit.a;
            case 15:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 16:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.c(0.5f);
                return Unit.a;
            case 17:
                ((LayerMenuOfflineDialog) obj).getClass();
                return Unit.a;
            case 18:
                return new PagingPlaceholderKey(((Integer) obj).intValue());
            case 19:
                return Unit.a;
            case 20:
                List list = (List) obj;
                return new ywh(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 21:
                ((Integer) obj).getClass();
                return y9a.b;
            case 22:
                ((Integer) obj).getClass();
                return -1;
            case 23:
                return Unit.a;
            case 24:
                ((twh) obj).getClass();
                return new d5f(pjf.m(2));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((twh) obj).getClass();
                return new d5f(pjf.m(2));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Bundle) obj).getClass();
                return CommunityFeedConfiguration.Timeline.b;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                y20 y20Var = (y20) obj;
                y20Var.getClass();
                if (y20Var instanceof e20) {
                    return dpy.e(R.string.share_memory_unlock_discount, dpy.f(mri.J((e20) y20Var, true)));
                }
                return y20Var instanceof x20 ? n4i.f : n4i.e;
            default:
                return Unit.a;
        }
    }

    public /* synthetic */ cpg(byte b) {
        this.b = b;
    }

    public /* synthetic */ cpg(m1i m1iVar) {
        this.b = (byte) 18;
    }
}
