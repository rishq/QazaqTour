package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.ui.PlayerView;
import com.alltrails.alltrails.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nsi implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q3j c;

    public /* synthetic */ nsi(q3j q3jVar, byte b) {
        this.b = b;
        this.c = q3jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        q3j q3jVar = this.c;
        switch (b) {
            case 0:
                ((gj9) obj).getClass();
                return new rsi(q3jVar, (byte) 0);
            case 1:
                Context context = (Context) obj;
                context.getClass();
                View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.clippable_video_player, (ViewGroup) null, false).findViewById(R.id.player_view);
                viewFindViewById.getClass();
                PlayerView playerView = (PlayerView) viewFindViewById;
                playerView.setPlayer(q3jVar.a);
                playerView.setUseController(true);
                playerView.setResizeMode(3);
                return playerView;
            default:
                ((gj9) obj).getClass();
                return new rsi(q3jVar, (byte) 1);
        }
    }
}
