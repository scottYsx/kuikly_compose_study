package pages

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View
import platformDate

@Page("test")
class TestPage : Pager(){
    override fun body(): ViewBuilder {
        val ctx=this;
        return {
//            View {
                attr{
                    allCenter();
                }
                Text {
                    attr {
                        text("TEST")

                    }
                    event{
                        click { clickParams ->
//                            val platformDate = platformDate()
//                            val currentTime = platformDate.getCurrentDateTime()
                            val pl=platformDate();
                            print(pl)
                            print("scott")

                        }
                    }
                }
//            }
        }
    }
}
