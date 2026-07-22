import { useState } from "react";
import FileUpload from "./components/FileUpload";
import FileList from "./components/FileList";


function App() {


    const [refresh, setRefresh] = useState(0);

    const handleUpload = () => {

        setRefresh(value => value + 1);

    };

    return (

        <>
            <h1>
                Secure File Service
            </h1>
            <FileUpload
                onUploaded={handleUpload}
            />
            <hr />
            <FileList
                refresh={refresh}
            />
        </>

    );
}


export default App;