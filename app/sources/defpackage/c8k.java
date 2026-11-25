package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import com.facebook.shimmer.ShimmerFrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c8k extends efl {
    public final MapShareFragment d;
    public final MapShareFragment e;
    public final ArrayList f = new ArrayList();
    public Bitmap g;

    public c8k(MapShareFragment mapShareFragment, MapShareFragment mapShareFragment2) {
        this.d = mapShareFragment;
        this.e = mapShareFragment2;
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.f.size();
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        j6q j6qVar = (j6q) hVar;
        j6qVar.getClass();
        Object obj = this.f.get(i);
        obj.getClass();
        final a8k a8kVar = (a8k) obj;
        Context context = j6qVar.itemView.getContext();
        if (context == null) {
            return;
        }
        pd00 trailPhoto = a8kVar.getTrailPhoto();
        boolean zContains = ((ArrayList) this.b).contains(Integer.valueOf(i));
        View view = j6qVar.c;
        ImageView imageView = j6qVar.b;
        view.setSelected(zContains);
        j6qVar.d.setSelected(zContains);
        view.setOnClickListener(new eu(this, a8kVar, (byte) 10));
        final byte b = 1;
        Drawable drawable = null;
        if (trailPhoto != null || a8kVar.getLocalId() != -1) {
            if (trailPhoto == null) {
                return;
            }
            String strC = obq.c(trailPhoto, context);
            if (TextUtils.isEmpty(trailPhoto.getLocalPath())) {
                if (strC != null) {
                    oy2.R(j6qVar.b, new String[]{strC}, null, null, null, new xyp(0, j6qVar, j6q.class, "photoSuccessListener", "photoSuccessListener()V", 0, (byte) 7), new Function0(this) { // from class: b8k
                        public final /* synthetic */ c8k c;

                        {
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b2 = b;
                            a8k a8kVar2 = a8kVar;
                            c8k c8kVar = this.c;
                            switch (b2) {
                                case 0:
                                    c8kVar.e.t0(a8kVar2.getRemoteId());
                                    break;
                                default:
                                    c8kVar.e.t0(a8kVar2.getRemoteId());
                                    break;
                            }
                            return Unit.a;
                        }
                    }, null, null, null, null, 3980);
                    return;
                }
                return;
            } else {
                String localPath = trailPhoto.getLocalPath();
                File file = localPath != null ? new File(localPath) : null;
                if (file != null) {
                    final byte b2 = 0;
                    oy2.P(j6qVar.b, file, new xyp(b2, j6qVar, j6q.class, "photoSuccessListener", "photoSuccessListener()V", 0, (byte) 6), strC, new Function0(this) { // from class: b8k
                        public final /* synthetic */ c8k c;

                        {
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b3 = b2;
                            a8k a8kVar2 = a8kVar;
                            c8k c8kVar = this.c;
                            switch (b3) {
                                case 0:
                                    c8kVar.e.t0(a8kVar2.getRemoteId());
                                    break;
                                default:
                                    c8kVar.e.t0(a8kVar2.getRemoteId());
                                    break;
                            }
                            return Unit.a;
                        }
                    }, 8);
                    return;
                }
                return;
            }
        }
        Bitmap bitmap = this.g;
        if (bitmap != null) {
            oy2.N(imageView, bitmap, new xyp(0, j6qVar, j6q.class, "photoSuccessListener", "photoSuccessListener()V", 0, (byte) 5));
            return;
        }
        ShimmerFrameLayout shimmerFrameLayout = j6qVar.a;
        if (i != 0) {
            shimmerFrameLayout.d();
            imageView.setImageDrawable(null);
            return;
        }
        shimmerFrameLayout.a();
        imageView.setBackgroundResource(R.drawable.add_photo_item);
        Drawable drawableQ = cn1.Q(imageView.getContext(), R.drawable.ic_denali_plus);
        if (drawableQ != null) {
            Context context2 = imageView.getContext();
            context2.getClass();
            TypedValue typedValue = new TypedValue();
            context2.getTheme().resolveAttribute(R.attr.denaliColorInteractivePrimary, typedValue, true);
            drawableQ.setTint(typedValue.data);
            drawable = drawableQ;
        }
        imageView.setImageDrawable(drawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = t3h.w;
        t3h t3hVar = (t3h) z68.c(layoutInflaterFrom, R.layout.item_photo_collection, viewGroup, false);
        t3hVar.getClass();
        return new j6q(t3hVar);
    }

    public final void p(long j) {
        a();
        int i = 0;
        for (Object obj : this.f) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            if (((a8k) obj).getLocalId() == j) {
                m(i);
                return;
            }
            i = i2;
        }
    }

    public final void q(List list) {
        list.getClass();
        ArrayList arrayListS = CollectionsKt.S(list);
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            arrayList.addAll(arrayListS);
            notifyDataSetChanged();
        } else {
            ke9 ke9VarV = oo3.v(new kt(arrayList, arrayListS), true);
            arrayList.clear();
            arrayList.addAll(arrayListS);
            ke9VarV.c(this);
        }
    }
}
