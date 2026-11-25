package defpackage;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s8a implements ho8 {
    public final /* synthetic */ m7i b;

    public s8a(EmojiCompatInitializer emojiCompatInitializer, m7i m7iVar) {
        this.b = m7iVar;
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        cn5.a(Looper.getMainLooper()).postDelayed(new u8a((byte) 0), 500L);
        this.b.c(this);
    }
}
