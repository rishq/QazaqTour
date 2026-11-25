package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.airbnb.lottie.LottieAnimationView;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.text.Charsets;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d43 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d43(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        byte b = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                i60 i60Var = (i60) obj2;
                InputStream inputStreamOpen = ((Resources) i60Var.i).getAssets().open("mapboxBaseLayerStyles/".concat((String) obj));
                inputStreamOpen.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                try {
                    String strQ = c.q(c.q(doy.a(bufferedReader), "{PORT}", String.valueOf(o3i.f), false), "{baseOverlaysURL}", (String) i60Var.k, false);
                    bufferedReader.close();
                    return strQ;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(bufferedReader, th);
                        throw th2;
                    }
                }
            case 1:
                return new File((File) obj2, oie.H((String) obj));
            case 2:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                String str = (String) obj;
                xkj xkjVar = LottieAnimationView.r;
                if (!lottieAnimationView.n) {
                    return jlj.b(lottieAnimationView.getContext(), str, null);
                }
                Context context = lottieAnimationView.getContext();
                HashMap map = jlj.a;
                return jlj.b(context, str, "asset_" + str);
            case 3:
                return Long.valueOf(((sfk) obj2).t.a((b40) obj));
            default:
                out outVar = (out) obj2;
                return d3j.y(outVar.a, (String) obj, (String) ((zs5) outVar.b).f.f);
        }
    }
}
