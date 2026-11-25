package defpackage;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jt extends c {
    public final /* synthetic */ byte b;
    public List c;
    public Object d;

    public jt(u8k u8kVar) {
        this.b = (byte) 2;
        this.d = u8kVar;
        this.c = y9a.b;
    }

    public void a(List list) {
        kt ktVar = new kt(this.c, list, (byte) 0);
        this.c = list;
        oo3.v(ktVar, true).c(this);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        switch (this.b) {
            case 0:
                return this.c.size();
            case 1:
                List list = this.c;
                if (list != null) {
                    return list.size();
                }
                return 0;
            default:
                return this.c.size();
        }
    }

    @Override // androidx.recyclerview.widget.c
    public int getItemViewType(int i) {
        wt wtVar;
        switch (this.b) {
            case 0:
                qt qtVar = (qt) this.c.get(i);
                if (qtVar != null) {
                    if (qtVar instanceof nt) {
                        wtVar = wt.PHOTO_ITEM_LOCAL;
                    } else if (qtVar instanceof mt) {
                        wtVar = wt.PHOTO_ITEM_ADD;
                    } else if (qtVar instanceof pt) {
                        wtVar = wt.PHOTO_ITEM_PLACEHOLDER;
                    } else if (qtVar instanceof ot) {
                        wtVar = wt.PHOTO_ITEM_REMOTE;
                    }
                    return wtVar.getViewTypeInt();
                }
                k530.a();
                return 0;
            default:
                return super.getItemViewType(i);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        yob yobVar;
        final byte b = 0;
        switch (this.b) {
            case 0:
                hVar.getClass();
                if (hVar instanceof d9q) {
                    Object obj = this.c.get(i);
                    final nt ntVar = obj instanceof nt ? (nt) obj : null;
                    final byte b2 = 1;
                    if (ntVar != null) {
                        final d9q d9qVar = (d9q) hVar;
                        Uri uri = Uri.parse(ntVar.d);
                        hi hiVar = d9qVar.a;
                        ConstraintLayout constraintLayout = (ConstraintLayout) hiVar.b;
                        ImageView imageView = (ImageView) hiVar.e;
                        TextView textView = (TextView) hiVar.c;
                        int dimensionPixelOffset = constraintLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.card_corner_radius);
                        uri.getClass();
                        oy2.Q(imageView, uri, Integer.valueOf(dimensionPixelOffset));
                        ((ImageView) hiVar.d).setOnClickListener(new View.OnClickListener() { // from class: b9q
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b3 = b;
                                nt ntVar2 = ntVar;
                                d9q d9qVar2 = d9qVar;
                                switch (b3) {
                                    case 0:
                                        d9qVar2.b.n(ntVar2);
                                        break;
                                    default:
                                        d9qVar2.b.c(ntVar2);
                                        break;
                                }
                            }
                        });
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: b9q
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b3 = b2;
                                nt ntVar2 = ntVar;
                                d9q d9qVar2 = d9qVar;
                                switch (b3) {
                                    case 0:
                                        d9qVar2.b.n(ntVar2);
                                        break;
                                    default:
                                        d9qVar2.b.c(ntVar2);
                                        break;
                                }
                            }
                        });
                        ((CardView) hiVar.f).setVisibility(ntVar.e ? 0 : 8);
                        textView.setVisibility(doy.c(ntVar.f));
                        textView.setText(d9qVar.itemView.getContext().getString(R.string.photo_cover));
                        textView.setBackground(cn1.Q(d9qVar.itemView.getContext(), R.drawable.photo_cover_label_background));
                    }
                    Object obj2 = this.c.get(i);
                    final ot otVar = obj2 instanceof ot ? (ot) obj2 : null;
                    if (otVar != null) {
                        final d9q d9qVar2 = (d9q) hVar;
                        hi hiVar2 = d9qVar2.a;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) hiVar2.b;
                        ImageView imageView2 = (ImageView) hiVar2.e;
                        TextView textView2 = (TextView) hiVar2.c;
                        oy2.R(imageView2, new String[]{otVar.d}, null, null, null, null, null, null, null, Integer.valueOf(constraintLayout2.getContext().getResources().getDimensionPixelOffset(R.dimen.card_corner_radius)), null, 3070);
                        ((ImageView) hiVar2.d).setOnClickListener(new View.OnClickListener() { // from class: c9q
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b3 = b;
                                ot otVar2 = otVar;
                                d9q d9qVar3 = d9qVar2;
                                switch (b3) {
                                    case 0:
                                        d9qVar3.b.n(otVar2);
                                        break;
                                    default:
                                        d9qVar3.b.c(otVar2);
                                        break;
                                }
                            }
                        });
                        imageView2.setOnClickListener(new View.OnClickListener() { // from class: c9q
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b3 = b2;
                                ot otVar2 = otVar;
                                d9q d9qVar3 = d9qVar2;
                                switch (b3) {
                                    case 0:
                                        d9qVar3.b.n(otVar2);
                                        break;
                                    default:
                                        d9qVar3.b.c(otVar2);
                                        break;
                                }
                            }
                        });
                        ((CardView) hiVar2.f).setVisibility(otVar.f ? (byte) 0 : (byte) 8);
                        textView2.setVisibility(doy.c(otVar.g));
                        textView2.setText(d9qVar2.itemView.getContext().getString(R.string.photo_cover));
                        textView2.setBackground(cn1.Q(d9qVar2.itemView.getContext(), R.drawable.photo_cover_label_background));
                    }
                }
                break;
            case 1:
                b6v b6vVar = (b6v) hVar;
                b6vVar.getClass();
                List list = this.c;
                if (list != null && (yobVar = (yob) list.get(i)) != null) {
                    b6vVar.a(a4v.a(yobVar, false));
                    b6vVar.itemView.setOnClickListener(new du(this, yobVar, b6vVar, (byte) 3));
                    break;
                }
                break;
            default:
                e9q e9qVar = (e9q) hVar;
                e9qVar.getClass();
                y.a("MapPhotosBottomSheetController", "binding position " + i);
                e9qVar.a(((w8q) this.c.get(i)).c);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (this.b) {
            case 0:
                lt ltVar = (lt) this.d;
                viewGroup.getClass();
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                wt.Companion.getClass();
                int i2 = ht.a[wt.values()[i].ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            k530.a();
                            return null;
                        }
                        View viewInflate = q6c.n(viewGroup).inflate(R.layout.photo_placeholder_item_view, viewGroup, false);
                        viewInflate.getClass();
                        return new hdq(viewInflate);
                    }
                    View viewInflate2 = layoutInflaterFrom.inflate(R.layout.photo_add_item_view, viewGroup, false);
                    if (viewInflate2 != null) {
                        ImageView imageView = (ImageView) viewInflate2;
                        return new rt(new ei(imageView, imageView, (byte) 5), ltVar);
                    }
                    k530.j("rootView");
                    return null;
                }
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.photo_item_view, viewGroup, false);
                int i3 = R.id.photo_item_highlight_label;
                TextView textView = (TextView) h7z.a(viewInflate3, R.id.photo_item_highlight_label);
                if (textView != null) {
                    i3 = R.id.photoItemImageView;
                    ImageView imageView2 = (ImageView) h7z.a(viewInflate3, R.id.photoItemImageView);
                    if (imageView2 != null) {
                        i3 = R.id.photoItemRemoveButton;
                        ImageView imageView3 = (ImageView) h7z.a(viewInflate3, R.id.photoItemRemoveButton);
                        if (imageView3 != null) {
                            i3 = R.id.photoItemRemoveButtonContainer;
                            CardView cardView = (CardView) h7z.a(viewInflate3, R.id.photoItemRemoveButtonContainer);
                            if (cardView != null) {
                                return new d9q(new hi((ConstraintLayout) viewInflate3, (View) textView, imageView2, (View) imageView3, (View) cardView, (byte) 2), ltVar);
                            }
                        }
                    }
                }
                k530.j("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i3)));
                return null;
            case 1:
                viewGroup.getClass();
                return new b6v(hi.c(LayoutInflater.from(viewGroup.getContext()), viewGroup));
            default:
                viewGroup.getClass();
                y.a("MapPhotosBottomSheetController", "creating new viewholder");
                return new e9q(viewGroup, (u8k) this.d);
        }
    }

    public jt(lt ltVar) {
        this.b = (byte) 0;
        this.d = ltVar;
        this.c = y9a.b;
    }

    @Override // androidx.recyclerview.widget.c
    public void onBindViewHolder(h hVar, int i, List list) {
        switch (this.b) {
            case 2:
                e9q e9qVar = (e9q) hVar;
                e9qVar.getClass();
                list.getClass();
                if (list.isEmpty()) {
                    super.onBindViewHolder(e9qVar, i, list);
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof List) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        e9qVar.a((List) it.next());
                    }
                }
                break;
            default:
                super.onBindViewHolder(hVar, i, list);
                break;
        }
    }
}
