package defpackage;

import android.content.Context;
import android.view.View;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ybq extends vb3 {
    public final /* synthetic */ byte e;
    public final boolean f;
    public final w9q g;
    public final z85 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ybq(boolean z, w9q w9qVar, z85 z85Var, byte b) {
        super(1L);
        this.e = b;
        w9qVar.getClass();
        switch (b) {
            case 1:
                super(1L);
                this.f = z;
                this.g = w9qVar;
                this.h = z85Var;
                break;
            case 2:
                super(1L);
                this.f = z;
                this.g = w9qVar;
                this.h = z85Var;
                break;
            default:
                this.f = z;
                this.g = w9qVar;
                this.h = z85Var;
                break;
        }
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        switch (this.e) {
            case 0:
                een eenVar = (een) dj20Var;
                eenVar.getClass();
                Context context = eenVar.d.getContext();
                String string = context.getString(R.string.photos_error_null_state_title);
                String strP = sh5.p(context, R.string.photos_error_null_state_message, string);
                String string2 = context.getString(R.string.retry);
                string2.getClass();
                pen penVar = new pen(R.drawable.illustration_denali_binoculars, string, strP, string2, context.getResources().getDimension(R.dimen.photo_null_state_large_top_margin_profile), context.getResources().getDimension(R.dimen.feed_null_state_bottom_margin), 16);
                nen nenVar = new nen(new zqi(new qyn(this, (byte) 18)));
                eenVar.w(penVar);
                eenVar.v(nenVar);
                break;
            case 1:
                een eenVar2 = (een) dj20Var;
                eenVar2.getClass();
                Context context2 = eenVar2.d.getContext();
                boolean z = this.f;
                String string3 = z ? context2.getString(R.string.photo_null_state_title_first_party) : context2.getString(R.string.photo_null_state_title_third_party);
                string3.getClass();
                String string4 = z ? context2.getString(R.string.photo_null_state_message_first_party) : context2.getString(R.string.photo_null_state_message_third_party);
                string4.getClass();
                String string5 = z ? context2.getString(R.string.explore_trails) : "";
                string5.getClass();
                pen penVar2 = new pen(R.drawable.illustration_denali_dandelion, string3, string4, string5, context2.getResources().getDimension(R.dimen.photo_null_state_large_top_margin_profile), context2.getResources().getDimension(R.dimen.feed_null_state_bottom_margin), 16);
                nen nenVar2 = new nen(new zqi(new qyn(this, (byte) 19)));
                eenVar2.w(penVar2);
                eenVar2.v(nenVar2);
                break;
            default:
                een eenVar3 = (een) dj20Var;
                eenVar3.getClass();
                Context context3 = eenVar3.d.getContext();
                String string6 = context3.getString(R.string.network_connection_required_title);
                String strP2 = sh5.p(context3, R.string.network_connection_required_text, string6);
                String string7 = context3.getString(R.string.retry);
                string7.getClass();
                pen penVar3 = new pen(R.drawable.illustration_denali_tent, string6, strP2, string7, context3.getResources().getDimension(R.dimen.photo_null_state_large_top_margin_profile), context3.getResources().getDimension(R.dimen.feed_null_state_bottom_margin), 16);
                nen nenVar3 = new nen(new zqi(new qyn(this, (byte) 20)));
                eenVar3.w(penVar3);
                eenVar3.v(nenVar3);
                break;
        }
    }

    @Override // defpackage.ub3
    public final int j() {
        byte b = this.e;
        return R.layout.null_state;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        byte b = this.e;
        ub3Var.getClass();
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ub3Var instanceof sjl;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        switch (this.e) {
            case 0:
                view.getClass();
                een eenVarU = een.u(view);
                eenVarU.getClass();
                return eenVarU;
            case 1:
                view.getClass();
                een eenVarU2 = een.u(view);
                eenVarU2.getClass();
                return eenVarU2;
            default:
                view.getClass();
                een eenVarU3 = een.u(view);
                eenVarU3.getClass();
                return eenVarU3;
        }
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        byte b = this.e;
        boolean z = this.f;
        z85 z85Var = this.h;
        switch (b) {
            case 0:
                z85Var.a(vzd.F(z), kf0.ServerError);
                break;
            case 1:
                z85Var.a(vzd.F(z), kf0.NoContent);
                break;
            default:
                z85Var.a(vzd.F(z), kf0.NoService);
                break;
        }
    }
}
