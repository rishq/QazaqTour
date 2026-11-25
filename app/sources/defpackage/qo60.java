package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.internal.zzas;
import com.google.android.gms.wearable.internal.zzca;
import com.google.android.gms.wearable.internal.zzcg;
import com.google.android.gms.wearable.internal.zzdv;
import com.google.android.gms.wearable.internal.zzeb;
import com.google.android.gms.wearable.internal.zzen;
import com.google.android.gms.wearable.internal.zzet;
import com.google.android.gms.wearable.internal.zzhy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qo60 extends po60 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo60(o33 o33Var, byte b) {
        super(o33Var);
        this.d = b;
    }

    @Override // defpackage.mq30
    public void E3(zzhy zzhyVar) {
        switch (this.d) {
            case 5:
                i4(new t660(wsy.h(zzhyVar.b), zzhyVar.c));
                break;
            default:
                super.E3(zzhyVar);
                break;
        }
    }

    @Override // defpackage.mq30
    public void b4(zzca zzcaVar) {
        switch (this.d) {
            case 6:
                i4(new Status(zzcaVar.b, null, null, null));
                break;
            default:
                super.b4(zzcaVar);
                break;
        }
    }

    @Override // defpackage.mq30
    public void c4(zzcg zzcgVar) {
        switch (this.d) {
            case 0:
                i4(new Status(zzcgVar.b, null, null, null));
                break;
            default:
                super.c4(zzcgVar);
                break;
        }
    }

    @Override // defpackage.mq30
    public void e4(zzdv zzdvVar) {
        switch (this.d) {
            case 1:
                Status statusH = wsy.h(zzdvVar.b);
                List<zzas> list = zzdvVar.c;
                HashMap map = new HashMap();
                if (list != null) {
                    for (zzas zzasVar : list) {
                        map.put(zzasVar.c, new yu30(zzasVar));
                    }
                }
                i4(new vv30(statusH, map));
                break;
            default:
                super.e4(zzdvVar);
                break;
        }
    }

    @Override // defpackage.mq30
    public void f4(zzeb zzebVar) {
        switch (this.d) {
            case 2:
                Status statusH = wsy.h(zzebVar.b);
                zzas zzasVar = zzebVar.c;
                i4(new lw30(statusH, zzasVar == null ? null : new yu30(zzasVar)));
                break;
            default:
                super.f4(zzebVar);
                break;
        }
    }

    @Override // defpackage.mq30
    public void g4(zzen zzenVar) {
        switch (this.d) {
            case 3:
                i4(new al60(wsy.h(zzenVar.b), zzenVar.c));
                break;
            default:
                super.g4(zzenVar);
                break;
        }
    }

    @Override // defpackage.mq30
    public void h4(zzet zzetVar) {
        switch (this.d) {
            case 4:
                ArrayList arrayList = new ArrayList();
                List list = zzetVar.c;
                if (list != null) {
                    arrayList.addAll(list);
                }
                i4(new bg60(wsy.h(zzetVar.b), arrayList));
                break;
            default:
                super.h4(zzetVar);
                break;
        }
    }
}
