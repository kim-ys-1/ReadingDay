package com.readingday.app.ui.booklist;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

import com.google.android.material.color.MaterialColors;

/** 배경을 진행률만큼 왼쪽부터 물결 모양으로 채우는 레이아웃 */
public class WaveLayout extends FrameLayout {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final ValueAnimator animator = ValueAnimator.ofFloat(0f, (float) (Math.PI * 2));
    private float progress; // 0 ~ 1

    public WaveLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        setWillNotDraw(false);
        paint.setColor(MaterialColors.getColor(this,
                com.google.android.material.R.attr.colorOnSurface));
        paint.setAlpha(30);
        animator.setDuration(3000);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setInterpolator(new LinearInterpolator());
        animator.addUpdateListener(a -> invalidate());
    }

    public void setProgress(float value) {
        progress = Math.max(0f, Math.min(1f, value));
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int w = getWidth();
        int h = getHeight();
        if (progress <= 0f) return;
        if (progress >= 1f) {
            canvas.drawRect(0, 0, w, h, paint);
            return;
        }
        float density = getResources().getDisplayMetrics().density;
        float edge = w * progress;
        float amplitude = 4 * density;
        float phase = (float) animator.getAnimatedValue();
        path.reset();
        path.moveTo(0, 0);
        for (float y = 0; y < h + density * 4; y += density * 4) {
            path.lineTo(edge + amplitude
                    * (float) Math.sin(y / (12 * density) + phase), y);
        }
        path.lineTo(0, h);
        path.close();
        canvas.drawPath(path, paint);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((View) getParent()).setClipToOutline(true);
        animator.start();
    }

    @Override
    protected void onDetachedFromWindow() {
        animator.cancel();
        super.onDetachedFromWindow();
    }
}
