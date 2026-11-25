package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ois implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ois(h hVar, Object obj, byte b) {
        this.a = b;
        this.b = hVar;
        this.c = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        Object obj = this.c;
        h hVar = this.b;
        switch (b) {
            case 0:
                Context context = ((pis) hVar).b;
                context.getClass();
                String str = ((jis) obj).b;
                String string = context.getString(R.string.location_clip_description);
                string.getClass();
                Object objD = tb20.D(context, str, string);
                Throwable thB = gct.b(objD);
                if (thB != null) {
                    y.b("RecordingTelemetrybindingHolder", "Error copying text to clipboard", thB);
                    return false;
                }
                Toast.makeText(context, context.getString(R.string.copied), 0).show();
                return true;
            default:
                view.getClass();
                evg.U(view, 0, new wi00((mk00) hVar, (fk00) obj));
                return true;
        }
    }
}
