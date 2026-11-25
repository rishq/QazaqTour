package defpackage;

import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kke extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kke(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        switch (this.b) {
            case 0:
                motionEvent.getClass();
                boolean zOnContextClick = super.onContextClick(motionEvent);
                lke lkeVar = (lke) this.c;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).j.invoke(motionEvent, l4nVar);
                }
                return zOnContextClick;
            default:
                return super.onContextClick(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.b) {
            case 0:
                motionEvent.getClass();
                boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
                lke lkeVar = (lke) this.c;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).h.invoke(motionEvent, l4nVar);
                }
                return zOnDoubleTap;
            case 1:
            default:
                return super.onDoubleTap(motionEvent);
            case 2:
                motionEvent.getClass();
                motionEvent.getX();
                motionEvent.getY();
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        switch (this.b) {
            case 0:
                motionEvent.getClass();
                boolean zOnDoubleTapEvent = super.onDoubleTapEvent(motionEvent);
                lke lkeVar = (lke) this.c;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).i.invoke(motionEvent, l4nVar);
                }
                return zOnDoubleTapEvent;
            default:
                return super.onDoubleTapEvent(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.b) {
            case 0:
                motionEvent.getClass();
                boolean zOnDown = super.onDown(motionEvent);
                lke lkeVar = (lke) this.c;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).a.invoke(motionEvent, l4nVar);
                }
                return zOnDown;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.b) {
            case 0:
                motionEvent2.getClass();
                boolean zOnFling = super.onFling(motionEvent, motionEvent2, f, f2);
                lke lkeVar = (lke) this.c;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).f.invoke(motionEvent, motionEvent2, l4nVar, new sbd(f, f2));
                }
                return zOnFling;
            case 1:
                return false;
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                motionEvent.getClass();
                super.onLongPress(motionEvent);
                Unit unit = Unit.a;
                lke lkeVar = (lke) obj;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).e.invoke(motionEvent, l4nVar);
                }
                break;
            case 1:
                vbq vbqVar = (vbq) obj;
                View.OnLongClickListener onLongClickListener = vbqVar.s;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(vbqVar.i);
                }
                break;
            default:
                super.onLongPress(motionEvent);
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.b) {
            case 0:
                motionEvent2.getClass();
                boolean zOnScroll = super.onScroll(motionEvent, motionEvent2, f, f2);
                lke lkeVar = (lke) this.c;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).d.invoke(motionEvent, motionEvent2, l4nVar, new sbd(f, f2));
                }
                return zOnScroll;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        switch (this.b) {
            case 0:
                motionEvent.getClass();
                super.onShowPress(motionEvent);
                Unit unit = Unit.a;
                lke lkeVar = (lke) this.c;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).b.invoke(motionEvent, l4nVar);
                }
                break;
            default:
                super.onShowPress(motionEvent);
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        switch (this.b) {
            case 0:
                motionEvent.getClass();
                boolean zOnSingleTapConfirmed = super.onSingleTapConfirmed(motionEvent);
                lke lkeVar = (lke) this.c;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).g.invoke(motionEvent, l4nVar);
                }
                return zOnSingleTapConfirmed;
            default:
                return super.onSingleTapConfirmed(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                motionEvent.getClass();
                boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
                lke lkeVar = (lke) obj;
                l4n l4nVar = lkeVar.b;
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).c.invoke(motionEvent, l4nVar);
                }
                return zOnSingleTapUp;
            case 1:
            case 2:
            default:
                return super.onSingleTapUp(motionEvent);
            case 3:
                motionEvent.getClass();
                ((yf30) obj).b.invoke(new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY()));
                return true;
            case 4:
                motionEvent.getClass();
                ((fm30) obj).c.invoke(new Point((int) motionEvent.getX(), (int) motionEvent.getY()));
                return true;
        }
    }
}
