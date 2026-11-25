package defpackage;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.alltrails.magicimagepager.MagicImagePager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vnj extends c {
    public final /* synthetic */ MagicImagePager b;

    public vnj(MagicImagePager magicImagePager) {
        this.b = magicImagePager;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.b.getNumImages();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        wnj wnjVar = (wnj) hVar;
        wnjVar.getClass();
        ImageView imageView = wnjVar.a;
        MagicImagePager magicImagePager = this.b;
        imageView.setOnClickListener(new unj(magicImagePager, i, (byte) 0));
        Function2<ImageView, Integer, Unit> magicImagePagerLoader = magicImagePager.getMagicImagePagerLoader();
        if (magicImagePagerLoader != null) {
            magicImagePagerLoader.invoke(imageView, Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        return new wnj(viewGroup);
    }
}
