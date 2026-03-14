package org.example.franksexamplejavafx;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Rectangle2D;
import javafx.scene.ImageCursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.*;
import java.util.List;
import javafx.scene.image.Image;



public class HelloApplication extends Application implements EventHandler
{
    //buttons, fields and panes
    Label tfData = new Label();
    Button btnClick;

    //screen
    Pane pane = new Pane();
    Rectangle2D screenSize = Screen.getPrimary().getVisualBounds();
    double width = screenSize.getWidth();
    double height = screenSize.getHeight();

    //counters and numbers
    int counter = 0;
    double timeStart = System.currentTimeMillis();
    int shrekSpeed = 750;
    Random random = new Random();

    //images
    Image shrek = new Image(HelloApplication.class.getResource("/shrek-removebg-preview.png").toExternalForm()); // foran png eller andre filer signalere at den skal kigge i resource folder
    ImageView imageView;
    Image angryShrek = new Image(HelloApplication.class.getResource("/shrekReddie.png").toExternalForm());
    Image crossHairImg = new Image(HelloApplication.class.getResource("/RedCrossHair.png").toExternalForm());
    // setter midtpunktet af crosshaired som der hvor man klikker
    ImageCursor crossHair = new ImageCursor(crossHairImg,crossHairImg.getWidth() / 2, crossHairImg.getHeight() / 2);


    //sound Effects
    AudioClip bgMusic = new AudioClip(HelloApplication.class.getResource("/bgMusic.wav").toExternalForm());
    AudioClip dmgSound = new AudioClip(HelloApplication.class.getResource("/donkey-shrek.wav").toExternalForm());
    AudioClip gunShot = new AudioClip(HelloApplication.class.getResource("/pistolShot.wav").toExternalForm());
    //HelloApplication.class kører før getClass() så programmet chrasher ikke fordi toExternalForm ikke kan finde en fil og retunere null
    //getClass kører først når den bliver kaldt i Start metoden
    //toExternalForm() returnere en URL i form af en String og ikke et URL objekt som toURL

    //list
    List<Shape> shapesList = new ArrayList<>();

    public HelloApplication() throws IOException {
    }

    /**
     * Creates and returns a rectangle
     */
    private Rectangle createRectangle()
    {
        Rectangle rectangle = new Rectangle(random.nextInt(300),random.nextInt(300));
        rectangle.setLayoutX(random.nextDouble(width));
        rectangle.setLayoutY(random.nextDouble(height));
        rectangle.setFill(randomColor());

        return rectangle;
    }

    /**
     * Creates and returns a polygon
     */
    private Polygon createPolygon()
    {
        Polygon polygon = new Polygon(
                random.nextInt(300),random.nextInt(300),random.nextInt(300),
                random.nextInt(300),random.nextInt(300),random.nextInt(300));
        polygon.setLayoutX(random.nextDouble(width));
        polygon.setLayoutY(random.nextDouble(height));
        polygon.setFill(randomColor());

        return polygon;
    }

    /**
     * Creates and returns a circle
     */
    private Circle createCircle()
    {
        Circle circle = new Circle(random.nextInt(300),random.nextInt(300),random.nextInt(300));
        circle.setCenterX(random.nextDouble(width));
        circle.setCenterY(random.nextDouble(height));
        circle.setFill(randomColor());

        return circle;
    }

    /**
     * Creates and returns a random color
     */
    private Color randomColor()
    {
        return new Color(random.nextDouble(), random.nextDouble(), random.nextDouble(), random.nextDouble());
    }


    /**
     * Changes button and label position
     */
    AnimationTimer buttonLabelTimer = new AnimationTimer()
    {
        double previousTime = -1;
        @Override
        public void handle(long l)
        {
            double currentTime = System.currentTimeMillis();
            if (currentTime - previousTime >= shrekSpeed)
            {
                btnClick.setLayoutX(random.nextDouble(width-100));
                btnClick.setLayoutY(random.nextDouble(height-100));
                tfData.setLayoutX(random.nextDouble(width-100));
                tfData.setLayoutY(random.nextDouble(height-100));
                if (!bgMusic.isPlaying()) {bgMusic.play();}
                previousTime = currentTime;
            }
        }
        @Override
        public void start()
        {
            super.start();
            previousTime = System.currentTimeMillis();
        }
        @Override
        public void stop()
        {
            super.stop();
            previousTime = -1;
        }
    };

    /**
     * Changes button sprite
     */
    AnimationTimer shrekChangeTimer = new AnimationTimer()
    {
        double previousTime = -1;
        @Override
        public void handle(long l)
        {
            double currentTime = System.currentTimeMillis();
            if (currentTime - previousTime >= 1000)
            {
                previousTime = currentTime;
                if (imageView.getImage().equals(angryShrek))
                {
                    imageView.setImage(shrek);
                    stop();
                }
            }
        }

        @Override
        public void start()
        {
            super.start();
            previousTime = System.currentTimeMillis();
        }
        @Override
        public void stop()
        {
            super.stop();
            previousTime = -1;
        }
    };


    /**
     * Creates random objects
     */
    AnimationTimer createRandomObjectsTimer = new AnimationTimer()
    {
        @Override
        public void handle(long l)
        {
            int randomNumber = random.nextInt(3);

            if (randomNumber == 0)
            {
                Rectangle rectangle = createRectangle();
                pane.getChildren().add(rectangle);
                shapesList.add(rectangle);
            }
            if (randomNumber == 1)
            {
                Circle circle = createCircle();
                pane.getChildren().add(circle);
                shapesList.add(circle);
            }

            if (randomNumber == 2)
            {
                Polygon polygon = createPolygon();
                pane.getChildren().add(polygon);
                shapesList.add(polygon);
            }

            if (shapesList.size() > 500)
            {
                Shape shape = shapesList.getFirst();
                pane.getChildren().remove(shape);
                shapesList.removeFirst();
            }
            btnClick.toFront();
            tfData.toFront();
        }
    };


    /**
     * Defines the initial layout
     */
    @Override
    public void start(Stage stage) throws IOException
    {
        imageView = new ImageView(shrek);
        btnClick = new Button();
        imageView.setFitHeight(shrek.getHeight() *0.25);
        imageView.setFitWidth(shrek.getWidth() *0.25);
        btnClick.setGraphic(imageView);
        btnClick.setLayoutX(250);
        btnClick.setLayoutY(350);
        btnClick.setOnAction(this);
        btnClick.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        btnClick.setOnMouseClicked(this::changeImage);

        bgMusic.setVolume(0.25);
        gunShot.setVolume(0.2);

        tfData = new Label();
        tfData.setLayoutX(250);
        tfData.setLayoutY(250);

        pane = new Pane();
        Scene scene = new Scene(pane, 500 , 500);
        stage.setMaximized(true);
        pane.getChildren().addAll(tfData, btnClick);

        scene.setCursor(crossHair);
        scene.setOnMouseClicked(e-> gunShot.play());

        stage.setTitle("Picasso Shrek Sn!per!");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Changes button sprite
     */
    public void changeImage(Event event)
    {
        gunShot.play();
        if(imageView.getImage().equals(shrek))
        {
            imageView.setImage(angryShrek);
            shrekChangeTimer.start();
            dmgSound.play();
        }
    }

    /**
     * Defines game state
     */
    @Override
    public void handle(Event event)
    {
        counter++;
        if (counter == 0)
        {
            System.out.println(timeStart);
        }
        if (counter == 1)
        {
            createRandomObjectsTimer.start();
            buttonLabelTimer.start();
        }
        if(counter == 10)
        {
            double timeEnd = System.currentTimeMillis();
            createRandomObjectsTimer.stop();
            buttonLabelTimer.stop();
            shrekChangeTimer.stop();
            btnClick.toFront();
            tfData.toFront();
            btnClick.setLayoutX(width/2);
            btnClick.setLayoutY(height/2);
            tfData.setLayoutX((width/2)-50);
            tfData.setLayoutY((height/2)-50);
            tfData.setText("UwW gayboiiii gut win heres ur time " + (timeEnd - timeStart) / 1000);
        }
    }
}
