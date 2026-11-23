# Lesson 6: Polymorphism and Abstraction



## PolymorphismDemo.java



### Program Description



Ang PolymorphismDemo.java kay nagpakita sa payment process gamit ang Cash ug GCash. Gipakita diri nga ang parehas nga method maoy muhatag ug lain-laing output depende sa payment type.



### Classes Used



- Payment – Ang parent class nga naay common payment method.

- CashPayment – Ang child class nga nagrepresent sa cash payment.

- GcashPayment – Ang child class nga nagrepresent sa GCash payment.



### How Polymorphism Works



Ang CashPayment ug GcashPayment naggamit sa pay() method gikan sa Payment class, pero giusab nila ang implementation niini. Ang CashPayment nagpakita nga cash ang gigamit sa pagbayad, samtang ang GcashPayment nagpakita nga GCash ang payment method.



Sa main method, gigamit ang Payment references para sa CashPayment ug GcashPayment objects. Bisan parehas ang method nga gitawag, lahi ang ipakita sa kada object.







## AbstractionDemo.java



### Program Description



Ang AbstractionDemo.java kay nagpakita sa paggamit sa musical instruments sama sa guitar ug piano. Gipakita niini nga ang mga instruments naay common function pero lahi-lahi ang ilang paagi sa pagpatukar.



### Classes Used



- Instrument – Ang abstract class nga nagsilbing basehan sa mga instruments.

- Guitar – Ang child class nga nagrepresent sa guitar.

- Piano – Ang child class nga nagrepresent sa piano.



### Methods Used



- play() – Method nga nagdesisyon kung unsaon pagpatukar sa matag instrument.

- tune() – Method nga nagpakita nga ready na ang instrument gamiton.



### How Abstraction Works



Ang Instrument class nagsilbing guide sa Guitar ug Piano. Dili kini mahimong object diretso kay abstract class man kini. Ang Guitar ug Piano maoy mohatag sa ilang kaugalingong code para sa play() method, pero pareho silang makagamit sa tune() method gikan sa Instrument class.







## Difference Between Polymorphism and Abstraction



Ang Polymorphism kay naghatag og lain-laing output gamit ang parehas nga method, depende sa object. Ang Abstraction kay naghatag og common structure sa mga classes ug nagpasimple sa paggamit sa methods pinaagi sa pagtago sa ilang implementation details.



### 1. Why is method overriding important in polymorphism? What happens if a child class does not override the parent's method?



Importante ang method overriding kay pinaagi niini, ang child class makahimo og kaugalingong behavior. Kung dili kini mo-override, ang inherited method sa parent class maoy gamiton.



### 2. Why can't we create an object directly from an abstract class? What is the purpose of this restriction?



Dili makahimo og object directly gikan sa abstract class kay dili pa kompleto ang mga methods niini. Kinahanglan ang child class maoy mohatag sa implementation aron magamit ang method.



### 3. If you need to add another child class to your polymorphism program, how would your existing code handle it?



Maghimo ko og bag-ong payment class nga mo-extend sa Payment ug mag-override sa pay() method. Mahimo na dayon kini gamiton uban sa existing program nga dili kinahanglan usbon ang ubang payment classes.



### 4. Can polymorphism and abstraction work together in a single program? Explain how and provide an example.



Oo, pwede silang magamit sa usa ka program. Pananglitan, ang Instrument mahimong abstract class nga naay play() method, ug ang Guitar ug Piano maoy mohatag sa ilang kaugalingong implementation. Kung gamiton ang parent reference sa pagtawag sa play(), ang method mo-execute depende sa object. Dinhi makita ang abstraction ug polymorphism.



### 5. As a future programmer, when would you use polymorphism, and when would you use abstraction?



Gamiton nako ang polymorphism kung gusto nako nga ang parehas nga method makahatag og lain-laing actions. Gamiton nako ang abstraction kung gusto nako maghimo og common structure sa related classes nga dili kinahanglan ipakita ang tanang implementation details. Makatabang ni sa paghimo og code nga mas flexible ug organize.

