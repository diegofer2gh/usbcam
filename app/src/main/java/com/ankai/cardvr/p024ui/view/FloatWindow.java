package com.ankai.cardvr.p024ui.view;

import com.die2ff.usbcam.R;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public class FloatWindow extends RelativeLayout implements View.OnTouchListener, View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public Context f473a;

    /* JADX INFO: renamed from: b */
    public View f474b;

    /* JADX INFO: renamed from: c */
    public float f475c;

    /* JADX INFO: renamed from: d */
    public int f476d;

    /* JADX INFO: renamed from: e */
    public int f477e;

    /* JADX INFO: renamed from: f */
    public int f478f;

    /* JADX INFO: renamed from: g */
    public int f479g;

    /* JADX INFO: renamed from: h */
    public float f480h;

    /* JADX INFO: renamed from: i */
    public boolean f481i;

    /* JADX INFO: renamed from: j */
    public WindowManager f482j;

    /* JADX INFO: renamed from: k */
    public WindowManager.LayoutParams f483k;

    /* JADX INFO: renamed from: l */
    public boolean f484l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f485m;

    /* JADX INFO: renamed from: n */
    public ValueAnimator f486n;

    /* JADX INFO: renamed from: o */
    public int f487o;

    /* JADX INFO: renamed from: p */
    public int f488p;

    /* JADX INFO: renamed from: q */
    public int f489q;

    /* JADX INFO: renamed from: r */
    public float f490r;

    /* JADX INFO: renamed from: s */
    public long f491s;

    /* JADX INFO: renamed from: t */
    public boolean f492t;

    /* JADX INFO: renamed from: u */
    public long f493u;

    /* JADX INFO: renamed from: v */
    public InterfaceC0192a f494v;

    /* JADX INFO: renamed from: w */
    public Runnable f495w;

    /* JADX INFO: renamed from: com.ankai.cardvr.ui.view.FloatWindow$a */
    public interface InterfaceC0192a {
        /* JADX INFO: renamed from: a */
        void mo157a(View view);
    }

    public FloatWindow(Context context) {
        super(context);
        this.f478f = 1;
        this.f479g = 1;
        this.f493u = 0L;
        this.f494v = null;
        this.f495w = new Runnable() { // from class: a.b.b.f.p.c
            @Override // java.lang.Runnable
            public final void run() {
                FloatWindow.this.m547c();
            }
        };
        this.f473a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m540a() {
        if (this.f484l) {
            return;
        }
        if (getTag() != null) {
            setTag(null);
            ValueAnimator valueAnimator = this.f485m;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f485m = null;
            }
            ValueAnimator valueAnimator2 = this.f486n;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f486n = null;
            }
            removeAllViews();
            this.f482j.removeView(this);
        }
        this.f484l = true;
        this.f483k = null;
        this.f482j = null;
    }

    /* JADX INFO: renamed from: b */
    public void m545b() {
        if (this.f484l || getTag() == null) {
            return;
        }
        setTag(null);
        ValueAnimator valueAnimator = this.f485m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f485m = null;
        }
        ValueAnimator valueAnimator2 = this.f486n;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f486n = null;
        }
        removeAllViews();
        this.f482j.removeView(this);
    }

    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m547c() {
        m549e();
        m546b(5);
    }

    /* JADX INFO: renamed from: d */
    public void m548d() {
        if (this.f484l) {
            return;
        }
        if (getTag() != null) {
            removeAllViews();
            addView(this.f474b, new RelativeLayout.LayoutParams(-1, -1));
            WindowManager.LayoutParams layoutParams = this.f483k;
            layoutParams.x = this.f478f;
            layoutParams.y = this.f479g;
            layoutParams.width = this.f476d;
            layoutParams.height = this.f477e;
            this.f482j.updateViewLayout(this, layoutParams);
            this.f474b.removeCallbacks(this.f495w);
            this.f474b.postDelayed(this.f495w, 200L);
            return;
        }
        setTag(true);
        setOnClickListener(this);
        setOnTouchListener(this);
        if (this.f482j == null) {
            this.f482j = (WindowManager) this.f473a.getSystemService("window");
        }
        if (this.f483k == null) {
            this.f483k = new WindowManager.LayoutParams();
            WindowManager.LayoutParams layoutParams2 = this.f483k;
            layoutParams2.format = 1;
            if (Build.VERSION.SDK_INT >= 26) {
                layoutParams2.type = 2038;
            } else {
                layoutParams2.type = 2003;
            }
            WindowManager.LayoutParams layoutParams3 = this.f483k;
            layoutParams3.flags = 16777224;
            layoutParams3.gravity = 8388659;
        }
        addView(this.f474b, new RelativeLayout.LayoutParams(-1, -1));
        WindowManager.LayoutParams layoutParams4 = this.f483k;
        layoutParams4.x = this.f478f;
        layoutParams4.y = this.f479g;
        layoutParams4.width = this.f476d;
        layoutParams4.height = this.f477e;
        this.f482j.addView(this, layoutParams4);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0065  */
    /* JADX INFO: renamed from: e */
    public final void m549e() {
        int width;
        if (this.f483k.x < ((int) (this.f482j.getDefaultDisplay().getWidth() * this.f480h))) {
            if (this.f483k.x != 1) {
                width = 1;
            } else {
                width = -1;
            }
        } else if (getMeasuredWidth() + this.f483k.x <= ((int) ((1.0f - this.f480h) * this.f482j.getDefaultDisplay().getWidth())) || this.f483k.x == (this.f482j.getDefaultDisplay().getWidth() - getMeasuredWidth()) - 1) {
            width = -1;
        } else {
            width = (this.f482j.getDefaultDisplay().getWidth() - getMeasuredWidth()) - 1;
        }
        if (width != -1) {
            ValueAnimator valueAnimator = this.f485m;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f485m = null;
            }
            this.f485m = ValueAnimator.ofInt(this.f483k.x, width).setDuration(Math.abs(this.f483k.x - width));
            this.f485m.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a.b.b.f.p.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    FloatWindow.this.m543a(valueAnimator2);
                }
            });
            this.f485m.start();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View view2 = this.f474b;
        if (view2 != null) {
            switch (view2.getId()) {
                case R.id.window_preview /* 2131034275 */:
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.f493u >= 250) {
                        this.f493u = jCurrentTimeMillis;
                    } else {
                        this.f493u = 0L;
                        InterfaceC0192a interfaceC0192a = this.f494v;
                        if (interfaceC0192a != null) {
                            interfaceC0192a.mo157a(this.f474b);
                        }
                    }
                    break;
                case R.id.window_status /* 2131034276 */:
                    InterfaceC0192a interfaceC0192a2 = this.f494v;
                    if (interfaceC0192a2 != null) {
                        interfaceC0192a2.mo157a(this.f474b);
                    }
                    break;
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            int identifier = this.f473a.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                this.f489q = this.f473a.getResources().getDimensionPixelSize(identifier);
            }
            this.f487o = (int) motionEvent.getX();
            this.f488p = (int) motionEvent.getY();
            this.f490r = 0.0f;
            this.f491s = System.currentTimeMillis();
            ValueAnimator valueAnimator = this.f485m;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f485m = null;
            }
            ValueAnimator valueAnimator2 = this.f486n;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f486n = null;
            }
            this.f492t = false;
            this.f474b.setAlpha(1.0f);
            return false;
        }
        if (action == 1) {
            if (!this.f492t) {
                this.f492t = System.currentTimeMillis() - this.f491s > 200;
            }
            m549e();
            m546b(5);
            return this.f492t;
        }
        if (action != 2) {
            return true;
        }
        if (!this.f481i || motionEvent.getPointerCount() <= 1) {
            this.f483k.x = (int) (motionEvent.getRawX() - this.f487o);
            this.f483k.y = (int) ((motionEvent.getRawY() - this.f488p) - this.f489q);
            if (!this.f484l) {
                this.f482j.updateViewLayout(this, this.f483k);
            }
        } else {
            float x = motionEvent.getX(0) - motionEvent.getX(1);
            float y = motionEvent.getY(0) - motionEvent.getY(1);
            float fSqrt = (float) Math.sqrt((y * y) + (x * x));
            float f = this.f490r;
            if (f == 0.0f) {
                this.f490r = fSqrt;
            } else if (f != fSqrt) {
                int i = (int) (fSqrt - f);
                if (Math.abs(i) > 1.0f) {
                    int width = this.f483k.width + i;
                    int i2 = this.f476d;
                    if (width < ((int) (i2 * 0.5f))) {
                        width = (int) (i2 * 0.5f);
                    } else if (width > ((int) (i2 * 1.5f)) && (width = (int) (i2 * 1.5f)) > this.f482j.getDefaultDisplay().getWidth()) {
                        width = this.f482j.getDefaultDisplay().getWidth();
                    }
                    int height = (this.f477e * width) / this.f476d;
                    if (height > this.f482j.getDefaultDisplay().getHeight()) {
                        height = this.f482j.getDefaultDisplay().getHeight();
                        width = (this.f476d * height) / this.f477e;
                    }
                    this.f490r = fSqrt;
                    WindowManager.LayoutParams layoutParams = this.f483k;
                    layoutParams.width = width;
                    layoutParams.height = height;
                    m549e();
                }
            }
        }
        return true;
    }

    public void setOnWindowClickListener(InterfaceC0192a interfaceC0192a) {
        this.f494v = interfaceC0192a;
    }

    /* JADX INFO: renamed from: b */
    public final void m546b(int i) {
        ValueAnimator valueAnimator = this.f486n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f486n = null;
        }
        float f = this.f475c;
        if (f != 1.0f) {
            final float f2 = i * 1000.0f;
            float f3 = f * f2;
            this.f486n = ValueAnimator.ofFloat(f2, f3).setDuration((long) (f2 - f3));
            this.f486n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a.b.b.f.p.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    FloatWindow.this.m541a(f2, valueAnimator2);
                }
            });
            this.f486n.start();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m542a(int i) {
        if (this.f484l || getTag() == null) {
            return;
        }
        m546b(i);
    }

    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m541a(float f, ValueAnimator valueAnimator) {
        if (this.f474b != null) {
            this.f474b.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue() / f);
        }
    }

    /* JADX INFO: renamed from: b */
    public FloatWindow m544b(float f) {
        if (f < 0.0f) {
            this.f475c = 0.0f;
        } else if (f > 1.0f) {
            this.f475c = 1.0f;
        } else {
            this.f475c = f;
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m543a(ValueAnimator valueAnimator) {
        this.f483k.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        WindowManager.LayoutParams layoutParams = this.f483k;
        this.f478f = layoutParams.x;
        this.f479g = layoutParams.y;
        if (this.f484l) {
            return;
        }
        this.f482j.updateViewLayout(this, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public FloatWindow m538a(View view) {
        this.f474b = view;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public FloatWindow m537a(int i, int i2) {
        this.f476d = i;
        this.f477e = i2;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public FloatWindow m536a(float f) {
        if (f < 0.0f) {
            this.f480h = 0.0f;
        } else if (f > 0.5f) {
            this.f480h = 0.5f;
        } else {
            this.f480h = f;
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public FloatWindow m539a(boolean z) {
        this.f481i = z;
        return this;
    }
}
