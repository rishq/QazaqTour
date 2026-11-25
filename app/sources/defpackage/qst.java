package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qst {
    public static final long f = UUID.randomUUID().getLeastSignificantBits();
    public static final long g = UUID.randomUUID().getLeastSignificantBits();
    public static final long h = UUID.randomUUID().getLeastSignificantBits();
    public final l8i a;
    public final Context b;
    public final z85 c;
    public final boolean d;
    public final float e;

    public qst(l8i l8iVar, Context context, z85 z85Var, boolean z, float f2) {
        l8iVar.getClass();
        context.getClass();
        z85Var.getClass();
        this.a = l8iVar;
        this.b = context;
        this.c = z85Var;
        this.d = z;
        this.e = f2;
    }

    public final ien a(Function0 function0) {
        Context context = this.b;
        String string = context.getString(R.string.network_connection_required_title);
        String strP = sh5.p(context, R.string.network_connection_required_text, string);
        String string2 = context.getString(R.string.retry);
        string2.getClass();
        pen penVar = new pen(R.drawable.illustration_denali_tent, string, strP, string2, this.e, 0.0f, 80);
        nen nenVar = new nen(new zqi(new pst(this, function0, (byte) 1)));
        this.c.a(vzd.G(this.d), kf0.NoService);
        return new ien(this.a, penVar, nenVar, h);
    }

    public final ien b(Function0 function0) {
        Context context = this.b;
        String string = context.getString(R.string.add_some_reviews);
        String strP = sh5.p(context, R.string.reviews_null_state_message, string);
        String string2 = context.getString(R.string.explore_qazaqtour);
        string2.getClass();
        pen penVar = new pen(R.drawable.illustration_denali_dandelion, string, strP, string2, this.e, 0.0f, 80);
        nen nenVar = new nen(new zqi(new pst(this, function0, (byte) 2)));
        this.c.a(vzd.G(this.d), kf0.NoContent);
        return new ien(this.a, penVar, nenVar, f);
    }

    public final ien c(Function0 function0) {
        Context context = this.b;
        String string = context.getString(R.string.reviews_error_null_state_title);
        String strP = sh5.p(context, R.string.reviews_error_null_state_message, string);
        String string2 = context.getString(R.string.retry);
        string2.getClass();
        pen penVar = new pen(R.drawable.illustration_denali_tent, string, strP, string2, this.e, 0.0f, 80);
        nen nenVar = new nen(new zqi(new pst(this, function0, (byte) 0)));
        this.c.a(vzd.G(this.d), kf0.ServerError);
        return new ien(this.a, penVar, nenVar, g);
    }
}
