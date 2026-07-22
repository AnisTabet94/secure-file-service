import { useState } from "react";
import {downloadFile, uploadFile} from "../api/fileApi";
import type {StoredFile} from "../types/StoredFile";


interface Props {
    onUploaded: () => void;
}

function FileUpload({ onUploaded }: Props) {

    const [file, setFile] = useState<File | null>(null);

    const [uploadedFile, setUploadedFile] =
        useState<StoredFile | null>(null);

    const [loading, setLoading] =
        useState(false);


    const handleUpload = async () => {

        if (!file) {
            alert("Choisissez un fichier");
            return;
        }

        try {

            setLoading(true);
            const result = await uploadFile(file);
            setUploadedFile(result);
            onUploaded();

        } catch (error) {

            console.error(error);
            alert("Erreur pendant l'envoi");

        } finally {

            setLoading(false);
        }

    };


    return (

        <div>
            <h2>
                Envoyer un fichier
            </h2>

            <input
                type="file"
                onChange={(e) =>
                    setFile(
                        e.target.files?.[0] ?? null
                    )
                }
            />

            <br />

            <button
                onClick={handleUpload}
                disabled={loading}
            >
                {loading
                    ? "Analyse en cours..."
                    : "Envoyer"
                }
            </button>


            {
                uploadedFile && (

                    <div>
                        <h3>
                            Résultat
                        </h3>

                        <p>
                            Nom :
                            {" "}
                            {uploadedFile.fileName}
                        </p>

                        <p>
                            Taille :
                            {" "}
                            {uploadedFile.size} octets
                        </p>

                        <p>
                            Statut :
                            {" "}
                            <strong>
                                {uploadedFile.status}
                            </strong>
                        </p>

                        <p>
                            ID :
                            {" "}
                            {uploadedFile.id}
                        </p>
                        <button
                            onClick={() =>
                                downloadFile(
                                    uploadedFile.id,
                                    uploadedFile.fileName
                                )
                            }
                            disabled={
                                uploadedFile.status !== "CLEAN"
                            }
                        >
                            Télécharger
                        </button>
                    </div>
                )
            }

        </div>

    );
}


export default FileUpload;