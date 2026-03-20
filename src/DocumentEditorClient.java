import java.util.*;
interface DocumentElement
{
    public abstract String render();
}
class TextElement implements DocumentElement
{
    private String text;
    public TextElement(String text)
    {
        this.text=text;
    }
    @Override
    public String render()
    {
        return text;
    }
}
class ImageElement implements DocumentElement
{
    private String imagepath;
    public ImageElement(String imagepath)
    {
        this.imagepath=imagepath;
    }
    @Override
    public String render()
    {
        return "[Image:"+imagepath+"]";
    }
}

class VideoElement implements DocumentElement
{
    private String videopath;
    public VideoElement(String videopath)
    {
        this.videopath=videopath;
    }
    @Override
    public String render()
    {
        return "[Video: "+videopath+"]";
    }
}
class Document
{
    private List<DocumentElement>documentElements=new ArrayList<>();
    public void addElement(DocumentElement element)
    {
        documentElements.add(element);
    }
    public List<DocumentElement>getElements()
    {
        return documentElements;
    }
     
}

class DocumentRenderer
{
    public String render(Document doc)
    {
        StringBuilder result=new StringBuilder();
        for(DocumentElement element:doc.getElements())
        {
            result.append(element.render());
        }
        return result.toString();
    }
}
interface Persistence
{
    public abstract void save(String data);
}

class FileStorage implements Persistence
{
    @Override
    public void save(String data)
    {
        System.out.println("Saving to the filestorage");
    }
}

class DBStorage implements Persistence 
{
    @Override
    public void save(String data)
    {
        System.out.println("Saving to the db");
    }
}

class CloudStorage implements Persistence
{
    @Override
    public void save(String data)
    {
        System.out.println("Saving to the cloud");
    }
}
class DocumentEditor
{
    private Document document;

    public DocumentEditor(Document document)
    {
        this.document=document;
    }
    public void addText(String text)
    {
        document.addElement(new TextElement(text));
    }
    public void addImage(String imagePath)
    {
        document.addElement(new ImageElement(imagePath));
    }
    public void addVideo(String videopath)
    {
        document.addElement(new VideoElement(videopath));
    }
}
public class DocumentEditorClient{
    public static void main(String[] args)
    {
        //internally documentelements=[] empty list is created in the memory
        Document document=new Document();

        //we are passing a reference not copying the document
        DocumentEditor editor=new DocumentEditor(document);

        //so when we are calling addText its calling document.addElement(new TextElement(text))
        //object is created and stored in the list 
        //documentElements = [
        //TextElement("Hello,manvitha!")
        //]
        editor.addText("Hello,manvitha!");
        editor.addImage("picture.jpg");
        editor.addVideo("video.mp4");

        //till here the document stores only the objects not strings
        DocumentRenderer renderer=new DocumentRenderer();
        String output=renderer.render(document);
        //as the document elements consists of textelement and image element internally it calls getelements() and it is returned
        System.out.println(output);

        List<Persistence>storages=new ArrayList<>();
        storages.add(new FileStorage());
        storages.add(new DBStorage());
        storages.add(new CloudStorage());

        for(Persistence storage:storages)
        {
            storage.save(output);
        }
    }
}